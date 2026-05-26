import { useEffect, useRef } from "react";
import Quill from "quill";
import "quill/dist/quill.snow.css";
import { saveDocument } from "../../services/documentService";
import { debounce } from "lodash";

export default function Editor() {
  const editorRef = useRef(null);
  const quillRef = useRef(null);

  useEffect(() => {
    if (quillRef.current) return; // ✅ prevent re-init

    quillRef.current = new Quill(editorRef.current, {
      theme: "snow",
    });
    const handler = debounce(() => {
      const delta = quillRef.current.getContents();
      saveDocument("doc-1", delta);
    }, 500);

    quillRef.current.on("text-change", handler);
  }, []);

  return (
    <div className="min-h-screen flex justify-center pt-10 bg-gray-100">
      <div className="bg-white w-[800px] p-10 shadow">
        <div ref={editorRef} />
      </div>
    </div>
  );
}
