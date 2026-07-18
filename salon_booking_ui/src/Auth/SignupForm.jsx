import { useFormik } from 'formik';
import { Button, Container, TextField, Typography } from '@mui/material'
import React from 'react'
import { useDispatch } from 'react-redux';
import { useNavigate } from 'react-router-dom';
import { registerUser } from '../Redux/Auth/action';

const SignupForm = () => {
    const dispatch = useDispatch();
    const navigate = useNavigate();
  const formik = useFormik({
          initialValues: {
            username: "",
            email: "",
            password: "",
            role: "CUSTOMER",
          },
          onSubmit: (values) => {
            console.log("Submitting", values);
            dispatch(registerUser({ userData: values, navigate }));
          },
      });
  
    return (
      <Container component={"main"} maxWith="xs">
          <div className='space-y-5'>
              <Typography className='text-center' variant='h5'>
                  Signup
              </Typography>
              <form className='space-y-5' onSubmit={formik.handleSubmit}>
                  <TextField variant='outlined' fullWidth name='username' id='username' label='Full Name' 
                      onChange={formik.handleChange} value={formik.values.username} required/>
  
                  <TextField variant='outlined' fullWidth name='email' id='email' label='Email Address'
                      onChange={formik.handleChange} value={formik.values.email} required/>
                
                <TextField variant='outlined' fullWidth name='password' id='password' label='Password Address'
                      onChange={formik.handleChange} value={formik.values.password} type='password' required/>
                  
                  <Button sx={{py: ".8rem"}} fullWidth variant='contained' type='submit'>Signup</Button>
              </form>
          </div>
      </Container>
    )
}

export default SignupForm