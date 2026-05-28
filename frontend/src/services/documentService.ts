import apiClient from "../lib/apiClient";

export const saveDocument = async (docId: string, delta: any) => {
  try {
    await apiClient.put(`/documents/${docId}`, {
      content: delta,
    });
  } catch (err) {
    console.error("Error saving document", err);
  }
};
export const getDocument = async (docId: string) => {
  try {
    const response = await apiClient.get(`/documents/${docId}`);

    return response.data;
  } catch (err) {
    console.error("Error while fetcing document", err);
  }
};
