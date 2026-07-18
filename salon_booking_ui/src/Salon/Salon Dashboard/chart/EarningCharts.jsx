import React, { useEffect } from 'react'
import { useDispatch, useSelector } from 'react-redux';
import { CartesianGrid, Legend, Line, LineChart, ResponsiveContainer, Tooltip, XAxis, YAxis } from 'recharts'
import { fetchEarnings } from '../../../Redux/Chart/action';
import { Backdrop, CircularProgress } from '@mui/material';

const data = [
  { name: "Jan", uv: 3480, pv: 400, amt:2000, },
  { name: "Feb", uv: 3470, pv: 300, amt:2100, },
  { name: "Mar", uv: 3460, pv: 500, amt:2200, },
];

const EarningCharts = () => {
    
    const dispatch = useDispatch()
    const {chart} = useSelector((store) => store)

    useEffect(() => {
        dispatch(fetchEarnings(localStorage.getItem("jwt")))
    }, []);

    // if(!chart.earnings.loading){
    //     <Backdrop open={true}>
    //         <CircularProgress color="inherit"/>
    //     </Backdrop>;
    // }
  
    if (chart.earnings.loading) {
    return (
        <Backdrop open={true}>
            <CircularProgress color="inherit"/>
        </Backdrop>
    );
}

  return (
    <div className="h-[40vh] w-full">
        <ResponsiveContainer width="100%" height="100%">
            <LineChart data={chart.earnings.data || []}>
    <XAxis dataKey="date"/>
    <YAxis />
    <Tooltip/>
    <Line type="monotone" dataKey="earning" stroke="#8884d8" />
</LineChart>
        </ResponsiveContainer>
    </div>
  )
}

export default EarningCharts 