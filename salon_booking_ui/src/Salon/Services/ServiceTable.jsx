import { IconButton, Paper, styled, Table, TableBody, TableCell, tableCellClasses, TableContainer, TableHead, TableRow } from "@mui/material";
import React from "react";
import { useDispatch, useSelector } from "react-redux";
import { fetchServicesBySalonId } from "../../Redux/Salon Service/action";
import { Edit } from "@mui/icons-material";

const StyledTableCell = styled(TableCell)(({ theme }) => ({
  [`&.${tableCellClasses.head}`]: {
    backgroundColor: theme.palette.common.black,
    color: theme.palette.common.white,
  },
  [`&.${tableCellClasses.body}`]: {
    fontSize: 14,
  },
}));

const StyledTableRow = styled(TableRow)(({ theme }) => ({
  '&:nth-of-type(odd)': {
    backgroundColor: theme.palette.action.hover,
  },
  // hide last border
  '&:last-child td, &:last-child th': {
    border: 0,
  },
}));

function createData(name, calories, fat, carbs, protein){
    return {name, calories, fat, carbs, protein};
}

const rows = [
  createData('Frozen yoghurt', 159, 6.0, 24, 4.0),
  createData('Ice cream sandwich', 237, 9.0, 37, 4.3),
  createData('Eclair', 262, 16.0, 24, 6.0),
  createData('Cupcake', 305, 3.7, 67, 4.3),
  createData('Gingerbread', 356, 16.0, 49, 3.9),
];

export default function ServiceTables() {

  const dispatch = useDispatch();
  const { salon, service } = useSelector((store) => store);

  React.useEffect(() => {
    if (salon.salon) {
      dispatch(
        fetchServicesBySalonId({
          salonId: salon.salon.id,
          jwt: localStorage.getItem("jwt"),
          categoryId: null,
        })
      )
    }
  }, [salon.salon]);

  return (
   <>
   <h1 className="pb-5 font-bold text-xl">Services</h1>
     <TableContainer component={Paper}>
        <Table sx={{ minWidth: 700 }} aria-label="customized table">
        <TableHead>
          <TableRow>
            <StyledTableCell>Image</StyledTableCell>
            <StyledTableCell align="right">Title</StyledTableCell>
            <StyledTableCell align="right">Price</StyledTableCell>
            <StyledTableCell align="right">Update</StyledTableCell>
          </TableRow>
        </TableHead>
        <TableBody>
            {/* {service.services.map((service) => (
                <StyledTableRow key={service.name}>
                    <StyledTableCell component='th' scope="row">
                        <div className="flex gap-1 flex-wrap">
                            <img className="w-20 rounded-md" src={service.image} alt="" />
                        </div>
                    </StyledTableCell>
                    <StyledTableCell align="right">{service.name}</StyledTableCell>
                    <StyledTableCell align="right">{service.price}</StyledTableCell>
                    <StyledTableCell className="space-y-2" align="right">
                        <IconButton>
                          <Edit/>
                        </IconButton>
                    </StyledTableCell>
                </StyledTableRow>
            ))} */}
            {Array.isArray(service.services) &&
  service.services.map((item) => (
    <StyledTableRow key={item.id || item.name}>
      <StyledTableCell component="th" scope="row">
        <div className="flex gap-1 flex-wrap">
          <img className="w-20 rounded-md" src={item.image} alt="" />
        </div>
      </StyledTableCell>
      <StyledTableCell align="right">{item.name}</StyledTableCell>
      <StyledTableCell align="right">{item.price}</StyledTableCell>
      <StyledTableCell className="space-y-2" align="right">
        <IconButton>
          <Edit />
        </IconButton>
      </StyledTableCell>
    </StyledTableRow>
  ))}
        </TableBody>
        </Table>
    </TableContainer>
   </>
  );
}