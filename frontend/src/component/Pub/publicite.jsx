
import "./publicite.css";

const ads = ["pub2.png", "pub3.png"];

export const Publicite = () => {
  return (
    <div className="p ">
      <div className="pub">
        {ads.map((img, i) => (
          <img key={i} src={img} />

        ))}
      
       
      </div>
    </div>
  );
};



