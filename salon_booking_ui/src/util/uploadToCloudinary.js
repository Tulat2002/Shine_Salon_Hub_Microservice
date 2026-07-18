export const uploadToCloudinary = async (pics) => {
    const cloud_name = "doyi7x2s3";

    if (pics) {
        const data = new FormData();
        data.append("file", pics);
        data.append("upload_preset", "shine_hub");
        data.append("cloud_name", cloud_name);

        const res = await fetch(
            `https://api.cloudinary.com/v1_1/${cloud_name}/image/upload`,
            { method: "post", body: data }
        );

        const fileData = await res.json();
        return fileData.url;
    } else {
    console.log("error during upload to cloudinary");
    }

}

// export const uploadToCloudinary = async (pics) => {
//   const cloud_name = "doyi7x2s3";

//   if (!pics) {
//     console.log("No file selected");
//     return;
//   }

//   const data = new FormData();
//   data.append("file", pics);
//   data.append("upload_preset", "shine_hub"); // nhớ đúng tên

//   try {
//     const res = await fetch(
//       `https://api.cloudinary.com/v1_1/${cloud_name}/image/upload`,
//       {
//         method: "POST",
//         body: data,
//       }
//     );

//     const fileData = await res.json();

//     console.log("STATUS:", res.status);
//     console.log("RESPONSE:", fileData); // 🔥 cái này quan trọng

//     return fileData.secure_url;
//   } catch (error) {
//     console.log("UPLOAD ERROR:", error);
//   }
// };