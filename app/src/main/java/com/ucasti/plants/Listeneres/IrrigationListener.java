package com.ucasti.plants.Listeneres;

import com.ucasti.plants.Database.Program;

public interface IrrigationListener {

    void onSendDate(long programID, String programName, String startIrrigation, String startIrrigationTime,
                    String endIrrigation, String endIrrigationTime, String numOfDay, String irrigationCycle
            , String sourceNext, Program program);

    void onPreviousClick(Program program,String sourcePrevious);

}
