import logo from './logo.svg';
import './App.css';
import { Button, ThemeProvider } from '@mui/material';
import greenTheme from './theme/greenTheme';
import Home from './Customer/Home/Home';
import SalonDetails from './Customer/Salon/Salon Details/SalonDetails';
import Bookings from './Customer/Booking/Bookings';
import Notifications from './Customer/Notification/Notifications';
import Navbar from './Customer/Navbar/Navbar';
import { Route, Routes } from 'react-router-dom';
import CustomerRoutes from './Routes/CustomerRoutes';
import SalonDashboard from './Salon/SalonDashboard';
import LoginForm from './Auth/LoginForm';
import Auth from './Auth/Auth';
import BecomePartner from './Salon/BecomePartner/BecomePartner';

function App() {
  return (
    <ThemeProvider theme={greenTheme}>
      <Routes>
        <Route path='/salon-dashboard/*' element={<SalonDashboard/>}/>
        <Route path='/register' element={<Auth/>}/>
        <Route path='/login' element={<Auth/>}/>
        <Route path='/become-partner' element={<BecomePartner/>}/>
        <Route path='*' element={<CustomerRoutes/>}/>
      </Routes>
    </ThemeProvider>
  );
}

export default App;
