import { Button, Container, TextField, Typography } from '@mui/material'
import React from 'react'

const OwnerDetailsForm = ({formik}) => {
  return (
    <Container component={"main"}>
        <div className='space-y-5'>
            <Typography className='text-center' variant='h5'>
                Owner Details
            </Typography>
            <form className='space-y-5' onSubmit={formik.handleSubmit}>
                <TextField variant='outlined' fullWidth name='username' id='username' label='Full Name' 
                    onChange={formik.handleChange} value={formik.values.username} required/>

                <TextField variant='outlined' fullWidth name='email' id='email' label='Email Address'
                    onChange={formik.handleChange} value={formik.values.email} required/>
            
            <TextField variant='outlined' fullWidth name='password' id='password' label='Password Address'
                    onChange={formik.handleChange} value={formik.values.password} type='password' required/>
                
            </form>
        </div>
    </Container>
  )
}

export default OwnerDetailsForm