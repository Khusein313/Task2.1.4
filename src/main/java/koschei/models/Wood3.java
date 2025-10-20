package koschei.models;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Wood3 {

    private final Rabbit4 rabbit;

    @Autowired                          //аннотация для автосвязывания через конструктор
    public Wood3(Rabbit4 rabbit) {              //теперь Rabbit4 будет связан с Wood3
        this.rabbit = rabbit;
    }

    @Override
    public String toString() {
        return ", на дереве заяц " + rabbit.toString();
    }
}
