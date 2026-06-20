


export const saveToken = (token) => {
  const now = new Date();

  const item = {
    value: token,
    expiry: now.getTime() + 2 * 60 * 60 * 1000, // 2h
  };

  localStorage.setItem("token", JSON.stringify(item));
};

export const getToken = () => {
  const itemStr = localStorage.getItem("token");

  if (!itemStr) return null;

  const item = JSON.parse(itemStr);
  const now = new Date();

  // Vérifie si le token est expiré
  if (now.getTime() > item.expiry) {
    localStorage.removeItem("token");
    return null;
  }

  return item.value;
};

export const logout = () => {
  localStorage.removeItem("token");

  window.location.reload();
};