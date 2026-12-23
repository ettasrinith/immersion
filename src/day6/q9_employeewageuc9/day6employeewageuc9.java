class empwagebuilder{
  String company;
  int wageperhour;
  int numofworkingdays;
  int maxhourspermonth;
  int totalwage;
  empwagebuilder(String company,int wageperhour,int numofworkingdays,int maxhourspermonth){
    this.company=company;
    this.wageperhour=wageperhour;
    this.numofworkingdays=numofworkingdays;
    this.maxhourspermonth=maxhourspermonth;
  }
  void computewage(){
    int fulldayhour=8;
    int parttimehour=8;
    totalwage=0;
    int totalworkinghours=0;
    int totalworkingdays=0;
    while(totalworkingdays<numofworkingdays&&totalworkinghours<maxhourspermonth){
      totalworkingdays++;
      int empcheck=(int)(Math.random()*3);
      int workinghours=0;
      if(empcheck==1){
        workinghours=fulldayhour;
      }else if(empcheck==2){
        workinghours=parttimehour;
      }
      if(totalworkinghours+workinghours>maxhourspermonth){
        workinghours=maxhourspermonth-totalworkinghours;
      }
      totalworkinghours=totalworkinghours+workinghours;
      totalwage=totalwage+workinghours*wageperhour;
    }
  }
}
public class day6employeewageuc9{
  public static void main(String[] args){
    System.out.println("welcome to employee wage computation program");
    empwagebuilder abc=new empwagebuilder("abc",20,20,100);
    abc.computewage();
    System.out.println(abc.company+" company total wage: "+abc.totalwage);
    empwagebuilder xyz=new empwagebuilder("xyz",25,22,110);
    xyz.computewage();
    System.out.println(xyz.company+" company total wage: "+xyz.totalwage);
    empwagebuilder pqr=new empwagebuilder("pqr",30,24,120);
    pqr.computewage();
    System.out.println(pqr.company+" company total wage: "+pqr.totalwage);
  }
}
