import java.util.ArrayList;
class companyempwage{
  String company;
  int wageperhour;
  int numofworkingdays;
  int maxhourspermonth;
  int totalwage;
  int[] dailywages;
  int daysworked;
  companyempwage(String company,int wageperhour,int numofworkingdays,int maxhourspermonth){
    this.company=company;
    this.wageperhour=wageperhour;
    this.numofworkingdays=numofworkingdays;
    this.maxhourspermonth=maxhourspermonth;
    dailywages=new int[numofworkingdays];
  }
}
class empwagebuilder{
  ArrayList<companyempwage> companies=new ArrayList<companyempwage>();
  void addcompany(String company,int wageperhour,int numofworkingdays,int maxhourspermonth){
    companies.add(new companyempwage(company,wageperhour,numofworkingdays,maxhourspermonth));
  }
  void computewage(){
    for(companyempwage company:companies){
      int fulldayhour=8;
      int parttimehour=8;
      company.totalwage=0;
      int totalworkinghours=0;
      int totalworkingdays=0;
      while(totalworkingdays<company.numofworkingdays&&totalworkinghours<company.maxhourspermonth){
        totalworkingdays++;
        int empcheck=(int)(Math.random()*3);
        int workinghours=0;
        if(empcheck==1){
          workinghours=fulldayhour;
        }else if(empcheck==2){
          workinghours=parttimehour;
        }
        if(totalworkinghours+workinghours>company.maxhourspermonth){
          workinghours=company.maxhourspermonth-totalworkinghours;
        }
        totalworkinghours=totalworkinghours+workinghours;
        int dailywage=workinghours*company.wageperhour;
        company.dailywages[totalworkingdays-1]=dailywage;
        company.totalwage=company.totalwage+dailywage;
      }
      company.daysworked=totalworkingdays;
    }
  }
  void printtotalwage(){
    for(companyempwage company:companies){
      System.out.println(company.company+" company total wage: "+company.totalwage);
    }
  }
}
public class day6employeewageuc13{
  public static void main(String[] args){
    System.out.println("welcome to employee wage computation program");
    empwagebuilder builder=new empwagebuilder();
    builder.addcompany("abc",20,20,100);
    builder.addcompany("xyz",25,22,110);
    builder.addcompany("pqr",30,24,120);
    builder.computewage();
    builder.printtotalwage();
    for(companyempwage company:builder.companies){
      System.out.println(company.company+" daily wages:");
      for(int i=0;i<company.daysworked;i++){
        System.out.println("day "+(i+1)+" wage: "+company.dailywages[i]);
      }
    }
  }
}
