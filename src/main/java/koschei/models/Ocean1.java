package koschei.models;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Ocean1 {

    @Autowired                  //аннотация для автосвязывания поля (Тперь Ocean1 как родитель для Island2)
    private Island2 island;

    @Override
    public String toString() {
        return "на океане остров " + island.toString();
    }
}
