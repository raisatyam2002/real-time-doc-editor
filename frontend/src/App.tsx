import "./App.css";
import Editor from "./components/editor/Editor";
import { Routes, Route } from "react-router-dom";
import Home from "./pages/Home";
function App() {
  return (
    <Routes>
      <Route path="/" element={<Home />} />
      <Route path="/document/:docId" element={<Editor />} />
    </Routes>
  );
}
export default App;
