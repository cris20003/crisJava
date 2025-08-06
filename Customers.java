public class Customers {
    private String name;
    private int id;
    private int acno;
    private boolean authorisedUser;
    private String emailId;
    private String phNo;
    

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAcno() {
        return acno;
    }

    public void setAcno(int acno) {
        this.acno = acno;
    }

    public boolean isAuthorisedUser() {
        return authorisedUser;
    }

    public void setAuthorisedUser(boolean authorisedUser) {
        this.authorisedUser = authorisedUser;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getPhNo() {
        return phNo;
    }

    public void setPhNo(String phNo) {
        this.phNo = phNo;
    }

    public static void main(String[] args) {
        Customers customer1 = new Customers();
        customer1.setName("Cris");
        customer1.setId(123);
        customer1.setAcno(21002100);
        customer1.setAuthorisedUser(true);
        customer1.setEmailId("jcris222@gmail.com");
        customer1.setPhNo("1234567890");

        Customers customer2 = new Customers();
        customer2.setName("Franklin");
        customer2.setId(124);
        customer2.setAcno(21002101);
        customer2.setAuthorisedUser(false);
        customer2.setEmailId("Franklin@gmail.com");
        customer2.setPhNo("0987654321");

        Customers customer3 = new Customers();
        customer3.setName("Ayana");
        customer3.setId(125);
        customer3.setAcno(21002102);
        customer3.setAuthorisedUser(true);
        customer3.setEmailId("Ayana@gmail.com");
        customer3.setPhNo("1122334455");

        System.out.println("Customer 1:");
        System.out.println("Name: " + customer1.getName());
        System.out.println("ID: " + customer1.getId());
        System.out.println("Account Number: " + customer1.getAcno());
        System.out.println("Authorised User: " + customer1.isAuthorisedUser());
        System.out.println("Email ID: " + customer1.getEmailId());
        System.out.println("Phone Number: " + customer1.getPhNo());

        System.out.println("Customer 2:");
        System.out.println("Name: " + customer2.getName());
        System.out.println("ID: " + customer2.getId());
        System.out.println("Account Number: " + customer2.getAcno());
        System.out.println("Authorised User: " + customer2.isAuthorisedUser());
        System.out.println("Email ID: " + customer2.getEmailId());
        System.out.println("Phone Number: " + customer2.getPhNo());

        System.out.println("Customer 3:");
        System.out.println("Name: " + customer3.getName());
        System.out.println("ID: " + customer3.getId());
        System.out.println("Account Number: " + customer3.getAcno());
        System.out.println("Authorised User: " + customer3.isAuthorisedUser());
        System.out.println("Email ID: " + customer3.getEmailId());
        System.out.println("Phone Number: " + customer3.getPhNo());
    }
}ja