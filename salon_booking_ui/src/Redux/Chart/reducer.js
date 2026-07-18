// import { CREATE_CATEGORY_FAILURE, CREATE_CATEGORY_REQUEST, CREATE_CATEGORY_SUCCESS, DELETE_CATEGORY_FAILURE, DELETE_CATEGORY_REQUEST, DELETE_CATEGORY_SUCCESS, FETCH_BOOKINGS_FAILURE, FETCH_BOOKINGS_REQUEST, FETCH_BOOKINGS_SUCCESS, FETCH_EARNINGS_FAILURE, FETCH_EARNINGS_REQUEST, FETCH_EARNINGS_SUCCESS, GET_ALL_CATEGORIES_FAILURE, GET_ALL_CATEGORIES_REQUEST, GET_ALL_CATEGORIES_SUCCESS, GET_CATEGORIES_BY_SALON_FAILURE, GET_CATEGORIES_BY_SALON_REQUEST, GET_CATEGORIES_BY_SALON_SUCCESS, GET_CATEGORY_BY_ID_FAILURE, GET_CATEGORY_BY_ID_REQUEST, GET_CATEGORY_BY_ID_SUCCESS } from "./actionTypes";

// const initialState = {
//     earnings: {
//         loading: false,
//         // data: null,
//         data: [],
//         error: null,
//     },
//     bookings: {
//         loading: false,
//         // data: null,
//         data: [],
//         error: null,
//     },
// };

// export const chartReducer = (state = initialState, action) => {
//     switch (action.type) {
//         // Xử lý Earnings
//         case FETCH_EARNINGS_REQUEST:
//             return {
//                 ...state,
//                 earnings: { ...state.earnings, loading: true, error: null }
//             };
//         case FETCH_EARNINGS_SUCCESS:
//             return {
//                 ...state,
//                 earnings: { loading: false, data: action.payload || [], error: null }
//             };
//         case FETCH_EARNINGS_FAILURE:
//             return {
//                 ...state,
//                 earnings: { loading: false, data: null, error: action.payload }
//             };

//         // Xử lý Bookings
//         case FETCH_BOOKINGS_REQUEST:
//             return {
//                 ...state,
//                 bookings: { loading: true, data: null, error: null }
//             };
//         case FETCH_BOOKINGS_SUCCESS:
//             return {
//                 ...state,
//                 bookings: { loading: false, data: action.payload || [], error: null }
//             };
//         case FETCH_BOOKINGS_FAILURE:
//             return {
//                 ...state,
//                 bookings: { loading: false, data: null, error: action.payload }
//             };

//         default:
//             return state;
//     }
// };

// export default chartReducer;


import { 
    FETCH_BOOKINGS_FAILURE, 
    FETCH_BOOKINGS_REQUEST, 
    FETCH_BOOKINGS_SUCCESS, 
    FETCH_EARNINGS_FAILURE, 
    FETCH_EARNINGS_REQUEST, 
    FETCH_EARNINGS_SUCCESS 
} from "./actionTypes";

const initialState = {
    earnings: {
        loading: false,
        data: [],   // ✅ luôn là array
        error: null,
    },
    bookings: {
        loading: false,
        data: [],   // ✅ luôn là array
        error: null,
    },
};

export const chartReducer = (state = initialState, action) => {
    switch (action.type) {

        // ===== EARNINGS =====
        case FETCH_EARNINGS_REQUEST:
            return {
                ...state,
                earnings: {
                    ...state.earnings,
                    loading: true,
                    error: null,
                    data: [], // ✅ reset về [] (tránh giữ data cũ)
                }
            };

        case FETCH_EARNINGS_SUCCESS:
            return {
                ...state,
                earnings: {
                    loading: false,
                    data: Array.isArray(action.payload) ? action.payload : [],
                    error: null
                }
            };

        case FETCH_EARNINGS_FAILURE:
            return {
                ...state,
                earnings: {
                    loading: false,
                    data: [],   // ✅ KHÔNG BAO GIỜ null
                    error: action.payload
                }
            };


        // ===== BOOKINGS =====
        case FETCH_BOOKINGS_REQUEST:
            return {
                ...state,
                bookings: {
                    ...state.bookings,
                    loading: true,
                    error: null,
                    data: [], // ✅
                }
            };

        case FETCH_BOOKINGS_SUCCESS:
            return {
                ...state,
                bookings: {
                    loading: false,
                    data: Array.isArray(action.payload) ? action.payload : [],
                    error: null
                }
            };

        case FETCH_BOOKINGS_FAILURE:
            return {
                ...state,
                bookings: {
                    loading: false,
                    data: [],   // ✅ KHÔNG null
                    error: action.payload
                }
            };

        default:
            return state;
    }
};

export default chartReducer;