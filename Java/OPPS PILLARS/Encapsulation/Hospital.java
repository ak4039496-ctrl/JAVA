// Program: Hospital Name

public class Hospital {

    private String hospitalName;

    public void setHospitalName(String hospitalName) {

        this.hospitalName = hospitalName;
    }

    public String getHospitalName() {

        return hospitalName;
    }

    public static void main(String[] args) {

        Hospital h = new Hospital();

        h.setHospitalName("City Hospital");

        System.out.println(h.getHospitalName());
    }
}