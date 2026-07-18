/** @type {import('tailwindcss').Config} */
module.exports = {
  content: [
    "./src/**/*.{js,jsx,ts,tsx}", // Dòng này rất quan trọng để Tailwind tìm code của bạn
  ],
  theme: {
    extend: {
      colors:{
        'primary-color': "#019031",
        "secondary-color": "#EAF0F1"
      }
    },
  },
  plugins: [],
}