package teach.me.skills.lesson26;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;

@Log4j2
public class CheckboxElement extends BaseElement {

    public CheckboxElement(By locator, String name) {
        super(locator, name);
    }

    public boolean isChecked() {
        boolean checked = getElement().isSelected();
        log.info("Чекбокс '{}' отмечен: {}", name, checked);
        return checked;
    }

    public void check() {
        if (isChecked()) {
            log.info("Чекбокс '{}' уже отмечен, клик не нужен", name);
        } else {
            click();
        }
    }

    public void uncheck() {
        if (isChecked()) {
            click();
        } else {
            log.info("Чекбокс '{}' уже снят, клик не нужен", name);
        }
    }
}