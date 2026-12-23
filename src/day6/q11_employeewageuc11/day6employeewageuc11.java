interface iempwagebuilder{
  void addcompany(String company,int wageperhour,int numofworkingdays,int maxhourspermonth);
  void computewage();
  void printtotalwage();
}
class companyempwage{
  String company;
  int wageperhour;
  int numofworkingdays;
  int maxhourspermonth;
  int totalwage;
  companyempwage(String company,int wageperhour,int numofworkingdays,int maxhourspermonth){
    this.company=company;
    this.wageperhour=wageperhour;
    this.numofworkingdays=numofworkingdays;
    this.maxhourspermonth=maxhourspermonth;
  }
}
class empwagebuilder implements iempwagebuilder{
  companyempwage[] companies;
  int numofcompanies=0;
  empwagebuilder(int size){
    companies=new companyempwage[size];
  }
  @Override
  public void addcompany(String company,int wageperhour,int numofworkingdays,int maxhourspermonth){
    if(numofcompanies<companies.length){
      companies[numofcompanies]=new companyempwage(company,wageperhour,numofworkingdays,maxhourspermonth);
      numofcompanies++;
    }
  }
  @Override
  public void computewage(){
    for(companyempwage company:companies){
      if(company==null){
        continue;
      }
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
        company.totalwage=company.totalwage+workinghours*company.wageperhour;
      }
    }
  }
  @Override
  public void printtotalwage(){
    for(companyempwage company:companies){
      if(company!=null){
        System.out.println(company.company+" company total wage: "+company.totalwage);
      }
    }
  }
}
public class day6employeewageuc11{
  public static void main(String[] args){
    System.out.println("welcome to employee wage computation program");
    iempwagebuilder builder=new empwagebuilder(3);
    builder.addcompany("abc",20,20,100);
    builder.addcompany("xyz",25,22,110);
    builder.addcompany("pqr",30,24,120);
    builder.computewage();
    builder.printtotalwage();
  }
}
