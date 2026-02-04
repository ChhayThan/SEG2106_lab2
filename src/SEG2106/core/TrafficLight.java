package SEG2106.core;
/*PLEASE DO NOT EDIT THIS CODE*/
/*This code was generated using the UMPLE 1.19.0.3369 modeling language!*/



// line 1 "model.ump"
public class TrafficLight implements EventHandler
{
  @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
  public @interface umplesourcefile{int[] line();String[] file();int[] javaline();int[] length();}

  //------------------------
  // MEMBER VARIABLES
  //------------------------

  //TrafficLight State Machines
  enum Status {
    lowNorthAndSouthArrow,
    lowNorthAndSouthGreen,
    lowNorthAndSouthYellow,
    lowWestAndEastGreen,
    lowWestAndEastYellow,

    modNorthGreenAndArrow,
    modNorthYellow,
    modSouthGreenAndArrow,
    modSouthYellow,
    modWestAndEastGreen,
    modWestAndEastYellow,

    highNorthGreenAndArrow,
    highNorthYellow,
    highSouthGreenAndArrow,
    highSouthYellow,
    highWestGreenAndArrow,
    highWestAndEastGreen,
    highWestAndEastYellow
  }
  private Status status;
  //------------------------
  // CONSTRUCTOR
  //------------------------
  private TrafficLightManager trafficLightManager; 
  public TrafficLight(TrafficLightManager trafficLightManager)
  {
	this.trafficLightManager = trafficLightManager;
	  
	setStatus(Status.lowNorthAndSouthArrow);
    
    trafficLightManager.addEventHandler(this);
  }

//------------------------
  // INTERFACE
  //------------------------

  public String getStatusFullName()
  {
    String answer = status.toString();
    return answer;
  }

  public Status getStatus()
  {
    return status;
  }

  public boolean timerGreen() {
    boolean wasEventProcessed = false;

    Status aStatus = status;
    switch (aStatus) {
      case lowNorthAndSouthArrow:
        setStatus(Status.lowNorthAndSouthGreen);
        wasEventProcessed = true;
        break;

      case lowNorthAndSouthGreen:
        setStatus(Status.lowNorthAndSouthYellow);
        wasEventProcessed = true;
        break;

      case lowWestAndEastGreen:
        setStatus(Status.lowWestAndEastYellow);
        wasEventProcessed = true;
        break;

      case modNorthGreenAndArrow:
        setStatus(Status.modNorthYellow);
        wasEventProcessed = true;
        break;

      case modSouthGreenAndArrow:
        setStatus(Status.modSouthYellow);
        wasEventProcessed = true;
        break;

      case modWestAndEastGreen:
        setStatus(Status.modWestAndEastYellow);
        wasEventProcessed = true;
        break;

      case highNorthGreenAndArrow:
        setStatus(Status.highNorthYellow);
        wasEventProcessed = true;
        break;

      case highSouthGreenAndArrow:
        setStatus(Status.highSouthYellow);
        wasEventProcessed = true;
        break;

      case highWestGreenAndArrow:
        setStatus(Status.highWestAndEastGreen);
        wasEventProcessed = true;
        break;

      case highWestAndEastGreen:
        setStatus(Status.highWestAndEastYellow);
        wasEventProcessed = true;
        break;
      default:
        // Other states do respond to this event
        break;
    }

    return wasEventProcessed;
  }

  public boolean timerYellow() {
    boolean wasEventProcessed = false;

    Status aStatus = status;
    switch (aStatus) {
      case lowNorthAndSouthYellow:
        setStatus(Status.lowWestAndEastGreen);
        wasEventProcessed = true;
        break;

      case lowWestAndEastYellow:
        setStatus(Status.lowNorthAndSouthArrow);
        wasEventProcessed = true;
        break;

      case modNorthYellow:
        setStatus(Status.modSouthGreenAndArrow);
        wasEventProcessed = true;
        break;

      case modSouthYellow:
        setStatus(Status.modWestAndEastGreen);
        wasEventProcessed = true;
        break;

      case modWestAndEastYellow:
        setStatus(Status.modNorthGreenAndArrow);
        wasEventProcessed = true;
        break;

      case highNorthYellow:
        setStatus(Status.highSouthGreenAndArrow);
        wasEventProcessed = true;
        break;

      case highSouthYellow:
        setStatus(Status.highWestGreenAndArrow);
        wasEventProcessed = true;
        break;

      case highWestAndEastYellow:
        setStatus(Status.highNorthGreenAndArrow);
        wasEventProcessed = true;
        break;
      default:
        // Other states do respond to this event
        break;
    }

    return wasEventProcessed;
  }

  private void setStatus(Status aStatus) {
    status = aStatus;

    switch (status) {

      case lowNorthAndSouthArrow:
        trafficLightManager.northArrow();
        trafficLightManager.southArrow();
        trafficLightManager.westRed();
        trafficLightManager.eastRed();
        break;

      case lowNorthAndSouthGreen:
        trafficLightManager.northGreen();
        trafficLightManager.southGreen();
        trafficLightManager.westRed();
        trafficLightManager.eastRed();
        break;

      case lowNorthAndSouthYellow:
        trafficLightManager.northYellow();
        trafficLightManager.southYellow();
        trafficLightManager.westRed();
        trafficLightManager.eastRed();
        break;

      case lowWestAndEastGreen:
        trafficLightManager.northRed();
        trafficLightManager.southRed();
        trafficLightManager.westGreen();
        trafficLightManager.eastGreen();
        break;

      case lowWestAndEastYellow:
        trafficLightManager.northRed();
        trafficLightManager.southRed();
        trafficLightManager.westYellow();
        trafficLightManager.eastYellow();
        break;

      case modNorthGreenAndArrow:
        trafficLightManager.northGreenAndArrow();
        trafficLightManager.southRed();
        trafficLightManager.westRed();
        trafficLightManager.eastRed();
        break;

      case modNorthYellow:
        trafficLightManager.northYellow();
        trafficLightManager.southRed();
        trafficLightManager.westRed();
        trafficLightManager.eastRed();
        break;

      case modSouthGreenAndArrow:
        trafficLightManager.northRed();
        trafficLightManager.southGreenAndArrow();
        trafficLightManager.westRed();
        trafficLightManager.eastRed();
        break;

      case modSouthYellow:
        trafficLightManager.northRed();
        trafficLightManager.southYellow();
        trafficLightManager.westRed();
        trafficLightManager.eastRed();
        break;

      case modWestAndEastGreen:
        trafficLightManager.northRed();
        trafficLightManager.southRed();
        trafficLightManager.westGreen();
        trafficLightManager.eastGreen();
        break;

      case modWestAndEastYellow:
        trafficLightManager.northRed();
        trafficLightManager.southRed();
        trafficLightManager.westYellow();
        trafficLightManager.eastYellow();
        break;

      case highNorthGreenAndArrow:
        trafficLightManager.northGreenAndArrow();
        trafficLightManager.southRed();
        trafficLightManager.westRed();
        trafficLightManager.eastRed();
        break;

      case highNorthYellow:
        trafficLightManager.northYellow();
        trafficLightManager.southRed();
        trafficLightManager.westRed();
        trafficLightManager.eastRed();
        break;

      case highSouthGreenAndArrow:
        trafficLightManager.northRed();
        trafficLightManager.southGreenAndArrow();
        trafficLightManager.westRed();
        trafficLightManager.eastRed();
        break;

      case highSouthYellow:
        trafficLightManager.northRed();
        trafficLightManager.southYellow();
        trafficLightManager.westRed();
        trafficLightManager.eastRed();
        break;

      case highWestGreenAndArrow:
        trafficLightManager.northRed();
        trafficLightManager.southRed();
        trafficLightManager.westGreenAndArrow();
        trafficLightManager.eastRed();
        break;

      case highWestAndEastGreen:
        trafficLightManager.northRed();
        trafficLightManager.southRed();
        trafficLightManager.westGreen();
        trafficLightManager.eastGreen();
        break;

      case highWestAndEastYellow:
        trafficLightManager.northRed();
        trafficLightManager.southRed();
        trafficLightManager.westYellow();
        trafficLightManager.eastYellow();
        break;

      default:
        break;
    }
  }

  public void delete()
  {}

@Override
public boolean moderateTraffic() {
	boolean wasEventProcessed = false;
  setStatus(Status.modNorthGreenAndArrow);
  wasEventProcessed = true;
  
  return wasEventProcessed;
}

@Override
public boolean lowTraffic() {
  boolean wasEventProcessed = false;
  setStatus(Status.lowNorthAndSouthArrow);
  wasEventProcessed = true;
  
  return wasEventProcessed;
}

@Override
public boolean highTraffic() {
  boolean wasEventProcessed = false;
  setStatus(Status.highNorthGreenAndArrow);
  wasEventProcessed = true;
  
  return wasEventProcessed;
}

}