package EmergencyResponseCenter;

public class Emergency {
   private String CaseId;
   private String description;
   private int priority;
   
   public Emergency(String CaseId, String Description, int priority) {
	   this.CaseId = CaseId;
	   this.description = Description;
	   this.priority = priority;
	   
	   
	   
   }
	   public String getCaseId() {
		   return this.CaseId;
	   }
	   
	   public String getdescription() {
		   return this.description;
	   }
	   public int getpriority() {
		   return this.priority;
	   }
	   
	   public String toString() {
		   return String.format("[%s: %s - priority %d)", this.CaseId, this.description, this.priority);
		   
	   }
}
