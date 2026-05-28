import { useNavigate } from "react-router-dom";

function Home() {
  const navigate = useNavigate();

  const createDocument = () => {
    const docId = crypto.randomUUID();

    navigate(`/document/${docId}`);
  };

  return (
    <div className="min-h-screen bg-gray-100 flex items-center justify-center px-4">
      <div className="bg-white w-full max-w-2xl rounded-2xl shadow-xl p-12 text-center">
        <h1 className="text-5xl font-bold text-gray-900 mb-6">
          Collaborative Docs
        </h1>

        <p className="text-gray-600 text-lg leading-8 mb-10">
          Create and collaborate on documents in real time with WebSockets and
          CRDT powered synchronization.
        </p>

        <button
          onClick={createDocument}
          className="bg-black text-white px-8 py-4 rounded-xl text-lg font-medium hover:bg-gray-800 transition-all duration-200 hover:-translate-y-1"
        >
          Create New Document
        </button>
      </div>
    </div>
  );
}

export default Home;
