import { useEffect, useRef } from "react";
import Quill from "quill";
import "quill/dist/quill.snow.css";
import { saveDocument, getDocument } from "../../services/documentService";
import { debounce } from "lodash";
import { useNavigate, useParams } from "react-router-dom";
import {
  connectSocket,
  subscribeToDocument,
  sendDocumentUpdate,
} from "../../services/sokcetService";

export default function Editor() {
  const { docId } = useParams<{ docId: string }>();
  const navigate = useNavigate();

  useEffect(() => {
    if (!docId) {
      navigate("/");
    }
  }, [docId, navigate]);

  const editorRef = useRef<HTMLDivElement | null>(null);
  const quillRef = useRef<Quill | null>(null);
  const clientIdRef = useRef(crypto.randomUUID());
  useEffect(() => {
    const initializeEditor = async () => {
      if (!editorRef.current || !docId) return;

      // Initialize Quill
      const quill = new Quill(editorRef.current, {
        theme: "snow",
      });

      quillRef.current = quill;

      // Load existing document
      const document = await getDocument(docId);

      if (document?.content) {
        quill.setContents(document.content);
      }

      // Connect socket FIRST
      connectSocket(() => {
        // Subscribe ONLY after connection established
        subscribeToDocument(docId, (message) => {
          const data = JSON.parse(message.body);

          if (data.clientId === clientIdRef.current) {
            return;
          }

          quill.updateContents(data.content);
        });
      });
    };

    initializeEditor();

    return () => {
      quillRef.current = null;
    };
  }, [docId]);

  useEffect(() => {
    if (!docId || !quillRef.current) return;

    const quill = quillRef.current;

    const saveHandler = debounce(() => {
      const fullDocument = quill.getContents();

      saveDocument(docId, fullDocument);
    }, 300);

    const textChangeHandler = (delta: any, _oldDelta: any, source: string) => {
      if (source !== "user") return;

      sendDocumentUpdate(docId, delta, clientIdRef.current);

      saveHandler();
    };

    quill.on("text-change", textChangeHandler);

    return () => {
      quill.off("text-change", textChangeHandler);
    };
  }, [docId]);

  return (
    <div className="min-h-screen flex justify-center pt-10 bg-gray-100">
      <div className="bg-white w-[800px] p-10 shadow">
        <div ref={editorRef} />
      </div>
    </div>
  );
}
