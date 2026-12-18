public class Job {

    private String jobID;
    private String studentName;
    private String documentName;
    private int pages;

    Job(){
        jobID = "C1";
        studentName = "Abdi";
        documentName = "WWW.COM";
        pages = 5;
    }

    Job(String studentName, int pages, String jobID, String documentName){
        this.studentName = studentName;
        this.pages = pages;
        this.jobID = jobID;
        this.documentName = documentName;
    }



    public String getDocumentName() {
        return documentName;
    }

    public void setDocumentName(String documentName) {
        this.documentName = documentName;
    }

    public String getJobID() {
        return jobID;
    }

    public void setJobID(String jobID) {
        this.jobID = jobID;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void displayJob() {
        System.out.println("Job ID: " + jobID);
        System.out.println("Student Name: " + studentName);
        System.out.println("Document Name: " + documentName);
        System.out.println("Pages: " + pages);
        System.out.println("-------------------------");


    }

}