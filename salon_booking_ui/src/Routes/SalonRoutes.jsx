import React from 'react'
import { Route, Routes } from 'react-router-dom'
import HomePage from '../Salon/Salon Dashboard/HomePage'
import CreateServiceForm from '../Salon/Services/CreateServiceForm'
import TransactionTable from '../Salon/Transaction/Transaction'
import Notifications from '../Customer/Notification/Notifications'
import Payment from '../Salon/Payment/Payment'
import Category from '../Salon/Category/Category'
import ServiceTable from '../Salon/Services/ServiceTable';
import BookingTables from '../Salon/Booking/BookingTable'
import Profile from '../Salon/Profile/Profile'

const SalonRoutes = () => {
  return (
    <Routes>
        <Route path='/' element={<HomePage/>}/>
        <Route path='services' element={<ServiceTable/>}/>
        <Route path='/add-services' element={<CreateServiceForm/>}/>
        <Route path='/bookings' element={<BookingTables/>}/>
        <Route path='/category' element={<Category/>}/>
        <Route path='/transaction' element={<TransactionTable/>}/>
        <Route path='/notifications' element={<Notifications/>}/>
        <Route path='/payment' element={<Payment/>}/>
        <Route path='/account' element={<Profile/>}/>
    </Routes>
  )
}

export default SalonRoutes