import apiClient from "../lib/apiClient";

export const saveDocument = async (docId: string, delta: any) => {
  try {
    await apiClient.post(`/documents/${docId}`, {
      content: delta,
    });
  } catch (err) {
    console.error("Error saving document", err);
  }
};
