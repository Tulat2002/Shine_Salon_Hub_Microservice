import { searchSalons } from "./action";
import { CREATE_REVIEW_FAILURE, CREATE_REVIEW_REQUEST, CREATE_REVIEW_SUCCESS, CREATE_SALON_FAILURE, CREATE_SALON_REQUEST, CREATE_SALON_SUCCESS, DELETE_REVIEW_FAILURE, DELETE_REVIEW_REQUEST, DELETE_REVIEW_SUCCESS, FETCH_REVIEWS_FAILURE, FETCH_REVIEWS_REQUEST, FETCH_REVIEWS_SUCCESS, FETCH_SALON_BY_ID_FAILURE, FETCH_SALON_BY_ID_REQUEST, FETCH_SALON_BY_ID_SUCCESS, FETCH_SALON_BY_OWNER_FAILURE, FETCH_SALON_BY_OWNER_REQUEST, FETCH_SALON_BY_OWNER_SUCCESS, FETCH_SALONS_FAILURE, FETCH_SALONS_REQUEST, FETCH_SALONS_SUCCESS, SEARCH_SALONS_FAILURE, SEARCH_SALONS_REQUEST, SEARCH_SALONS_SUCCESS, UPDATE_REVIEW_FAILURE, UPDATE_REVIEW_REQUEST, UPDATE_REVIEW_SUCCESS, UPDATE_SALON_FAILURE, UPDATE_SALON_REQUEST, UPDATE_SALON_SUCCESS } from "./actionTypes";

const initialState = {
    reviews: [],
    loading: false,
    error: null
}

const reviewReducer = (state = initialState, action) => {
    switch (action.type) {
        case FETCH_REVIEWS_REQUEST:
        case CREATE_REVIEW_REQUEST:
        case UPDATE_REVIEW_REQUEST:
        case DELETE_REVIEW_REQUEST:
            return { ...state, loading: true, error: null };

        case FETCH_REVIEWS_SUCCESS:
            return { ...state, loading: false, reviews: action.payload };

        case CREATE_REVIEW_SUCCESS:
            return { 
                ...state, 
                loading: false, 
                reviews: [...state.reviews, action.payload] 
            };

        case UPDATE_REVIEW_SUCCESS:
            return {
                ...state,
                loading: false,
                reviews: state.reviews.map((review) =>
                    review.id === action.payload.id ? action.payload : review
                ),
            };

        case DELETE_REVIEW_SUCCESS:
            return {
                ...state,
                loading: false,
                reviews: state.reviews.filter((review) =>
                    review.id !== action.payload
                ),
            };

        case FETCH_REVIEWS_FAILURE:
        case CREATE_REVIEW_FAILURE:
        case UPDATE_REVIEW_FAILURE:
        case DELETE_REVIEW_FAILURE:
            return { ...state, loading: false, error: action.payload };

        default:
            return state;
    }
};

export default reviewReducer;