import React from 'react'
import Banner from './Banner'
import HomeServiceCard from './HomeServiceCard'
import { services } from '../../Data/services'
import SalonList from '../Salon/SalonList'

const Home = () => {
  return (
    <div className='space-y-20'> 
        <section>
            <Banner/>
        </section>
        <section className='space-y-10 lg:space-y-0 lg:flex items-center gap-5 px-20'>
            <div className='w-full lg:w-1/2'>
                <h1 className='text-2xl font-semibold pb-9'>
                    What are you looking for, Bestie?
                </h1>
                <div className='flex flex-wrap justify-center items-center gap-5'>
                    {
                        services.map((item) => <HomeServiceCard key={item.id} item={item}/>)
                    }
                </div>
            </div>

            <div className='w-full lg:w-1/2 border grid gap-3 grid-cols-2 grid-rows-12 h-[45vh] md:h-[90vh]'>
                
                <div className='row-span-7'>
                    <img className='h-full w-full rounded-md' src='https://plus.unsplash.com/premium_photo-1664537435495-b8cdd3f3ee6b?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8aGFpciUyMHNhbG9uJTIwY3V0fGVufDB8fDB8fHww' alt='' />
                </div>

                <div className='row-span-5'>
                    <img className='h-full w-full rounded-md' src='https://plus.unsplash.com/premium_photo-1677616799281-e1583ee2bdf0?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTN8fGhhaXIlMjBzYWxvbiUyMGN1dHxlbnwwfHwwfHx8MA%3D%3D' alt='' />
                </div>

                <div className='row-span-7'>
                    <img className='h-full w-full rounded-md' src='https://images.unsplash.com/photo-1595476108010-b4d1f102b1b1?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTB8fGhhaXIlMjBzYWxvbiUyMGN1dHxlbnwwfHwwfHx8MA%3D%3D' alt='' />
                </div>

                <div className='row-span-7'>
                    <img className='h-full w-full rounded-md' src='https://plus.unsplash.com/premium_photo-1664049686115-48c1152f8d2d?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTd8fGhhaXIlMjBzYWxvbiUyMGN1dHxlbnwwfHwwfHx8MA%3D%3D' alt='' />
                </div>

            </div>
        </section>
        <section className='px-20'>
            <h1 className='text-3xl font-bold pb-10'>Book your favorite salon</h1>
            <SalonList/>
        </section>
    </div>
  )
}

export default Home