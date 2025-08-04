package defpackage;

import android.app.Person;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import androidx.core.graphics.drawable.IconCompat;
import java.io.FileNotFoundException;

/* loaded from: classes.dex */
public abstract class vna {
    public static wna a(Person person) {
        IconCompat iconCompatA;
        CharSequence name = person.getName();
        if (person.getIcon() != null) {
            Icon icon = person.getIcon();
            PorterDuff.Mode mode = IconCompat.k;
            iconCompatA = zn6.a(icon);
        } else {
            iconCompatA = null;
        }
        String uri = person.getUri();
        String key = person.getKey();
        boolean zIsBot = person.isBot();
        boolean zIsImportant = person.isImportant();
        wna wnaVar = new wna();
        wnaVar.a = name;
        wnaVar.b = iconCompatA;
        wnaVar.c = uri;
        wnaVar.d = key;
        wnaVar.e = zIsBot;
        wnaVar.f = zIsImportant;
        return wnaVar;
    }

    public static Person b(wna wnaVar) throws FileNotFoundException {
        Person.Builder name = new Person.Builder().setName(wnaVar.a);
        Icon iconD = null;
        IconCompat iconCompat = wnaVar.b;
        if (iconCompat != null) {
            iconCompat.getClass();
            iconD = zn6.d(iconCompat, null);
        }
        return name.setIcon(iconD).setUri(wnaVar.c).setKey(wnaVar.d).setBot(wnaVar.e).setImportant(wnaVar.f).build();
    }
}
