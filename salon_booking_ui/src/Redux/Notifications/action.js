import api from "../../config/api";
import {
  FETCH_NOTIFICATIONS_REQUEST,
  FETCH_NOTIFICATIONS_SUCCESS,
  FETCH_NOTIFICATIONS_FAILURE,
  FETCH_NOTIFICATIONS_BY_USER_REQUEST,
  FETCH_NOTIFICATIONS_BY_USER_SUCCESS,
  FETCH_NOTIFICATIONS_BY_USER_FAILURE,
  FETCH_NOTIFICATIONS_BY_SALON_REQUEST,
  FETCH_NOTIFICATIONS_BY_SALON_SUCCESS,
  FETCH_NOTIFICATIONS_BY_SALON_FAILURE,
  MARK_NOTIFICATION_AS_READ_REQUEST,
  MARK_NOTIFICATION_AS_READ_SUCCESS,
  MARK_NOTIFICATION_AS_READ_FAILURE,
  ADD_NOTIFICATION,
} from "./actionTypes";

const API_URL = "/api/notifications";

// Lấy tất cả thông báo chung
export const fetchNotifications = () => async (dispatch) => {
  dispatch({ type: FETCH_NOTIFICATIONS_REQUEST });
  try {
    const response = await api.get(`${API_URL}`);
    dispatch({ type: FETCH_NOTIFICATIONS_SUCCESS, payload: response.data });
  } catch (error) {
    dispatch({ type: FETCH_NOTIFICATIONS_FAILURE, payload: error.message });
  }
};

// Lấy thông báo theo User ID
export const fetchNotificationsByUser = ({ userId, jwt }) => async (dispatch) => {
  dispatch({ type: FETCH_NOTIFICATIONS_BY_USER_REQUEST }); 
  try {
    const response = await api.get(`${API_URL}/user/${userId}`, {
      headers: { Authorization: `Bearer ${jwt}` },
    });
    console.log("fetch notifications", response.data);
    dispatch({ type: FETCH_NOTIFICATIONS_BY_USER_SUCCESS, payload: response.data });
  } catch (error) {
    console.log("error fetching notifications", error)
    dispatch({ type: FETCH_NOTIFICATIONS_BY_USER_FAILURE, payload: error.message })
  }
};

// Lấy thông báo cho Salon
export const fetchNotificationsBySalon = ({ salonId, jwt }) => async (dispatch) => {
  dispatch({ type: FETCH_NOTIFICATIONS_BY_SALON_REQUEST });
  try {
    const response = await api.get(`${API_URL}/salon-owner/salon/${salonId}`, {
      headers: { Authorization: `Bearer ${jwt}` },
    });
    console.log("fetch salon notifications", response.data);
    dispatch({ type: FETCH_NOTIFICATIONS_BY_SALON_SUCCESS, payload: response.data });
  } catch (error) {
    dispatch({ type: FETCH_NOTIFICATIONS_BY_SALON_FAILURE, payload: error.message });
  }
};

// Đánh dấu thông báo đã đọc
export const markNotificationAsRead = ({ notificationId, jwt }) => async (dispatch) => {
  dispatch({ type: MARK_NOTIFICATION_AS_READ_REQUEST });
  try {
    const response = await api.put(`${API_URL}/${notificationId}/read`,{}, {
      headers: { Authorization: `Bearer ${jwt}` },
    });
    console.log("mark notification as read", response.data);
    dispatch({ type: MARK_NOTIFICATION_AS_READ_SUCCESS, payload: response.data });
  } catch (error) {
    console.log("mark notification as read error - ", error)
    dispatch({ type: MARK_NOTIFICATION_AS_READ_FAILURE, payload: error.message });
  }
};
  
export const addNotification = (notification) => {
  return{
    type: ADD_NOTIFICATION,
    payload: notification,
  };
};