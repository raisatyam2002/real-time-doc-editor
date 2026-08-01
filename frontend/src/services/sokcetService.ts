import { stompClient } from "../lib/sokcetClient";

export const connectSocket = (onConnect: () => void) => {
  stompClient.onConnect = () => {
    console.log("Connected!");
    onConnect();
  };

  stompClient.activate();
};

export const subscribeToDocument = (
  docId: string,
  callback: (message: any) => void,
) => {
  stompClient.subscribe(`/topic/document/${docId}`, callback);
};

export const sendDocumentUpdate = (
  documentId: string,
  content: any,
  clientId: string,
) => {
  stompClient.publish({
    destination: "/app/document",

    body: JSON.stringify({
      documentId,
      content,
      clientId,
    }),
  });
};
