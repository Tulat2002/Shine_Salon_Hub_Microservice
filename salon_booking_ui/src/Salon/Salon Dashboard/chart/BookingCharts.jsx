import React, { useEffect } from 'react'
import { useDispatch, useSelector } from 'react-redux';
import { CartesianGrid, Legend, Line, LineChart, ResponsiveContainer, Tooltip, XAxis, YAxis } from 'recharts'
import { fetchBookings, fetchEarnings } from '../../../Redux/Chart/action';
import { Backdrop, CircularProgress } from '@mui/material';

const bookings = [{"2-12-2026": 499}]
const chartData = [{daily: "2-12-26", revenue: 499}]

const BookingCharts = () => {

    const dispatch = useDispatch()
    const {chart} = useSelector((store) => store)

    useEffect(() => {
        dispatch(fetchBookings(localStorage.getItem("jwt")))
    }, []);

    console.log("earnings chart", chart.bookings.data)

    // if(!chart.bookings.loading){
    //     <Backdrop open={true}>
    //         <CircularProgress color="inherit"/>
    //     </Backdrop>;
    // }

if (chart.bookings.loading) {
    return (
        <Backdrop open={true}>
            <CircularProgress color="inherit"/>
        </Backdrop>
    );
}

  return (
    <div className="h-[40vh] w-full">
            <ResponsiveContainer width="100%" height="100%">
                <LineChart data={chart.bookings.data || []}>
    <XAxis dataKey="date"/>
    <YAxis />
    <Tooltip/>
    <Line type="monotone" dataKey="earning" stroke="#8884d8" />
</LineChart>
            </ResponsiveContainer>
        </div>
  )
}

export default BookingCharts