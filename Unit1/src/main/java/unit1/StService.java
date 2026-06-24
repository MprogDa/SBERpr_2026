package unit1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import unit1.log.ILogger;

@Service
public class StService {
    @Autowired
    @Qualifier("ULogger")
    private ILogger logger;

    //@Autowired
    //public void setLogger(ILogger logger) {
    //    this.logger = logger;
    //}

    public void serv() {
        logger.log("ТекстЛога");
    }
}
