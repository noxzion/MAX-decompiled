package defpackage;

import android.content.Context;
import java.util.Arrays;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes.dex */
public final class ak3 {
    public final t97 a;

    public ak3(t97 t97Var) {
        this.a = t97Var;
    }

    public final void a(Context context) {
        String str = oyb.g;
        vqc vqcVar = (vqc) ((xzc) this.a.getValue());
        String string = vqcVar.g.getString("invite-long", null);
        if (string == null) {
            string = String.format(context.getString(whc.C), Arrays.copyOf(new Object[]{vqcVar.q(PmsKey.f47invitelink, "https://max.ru")}, 1));
        }
        oyb.R(context, string);
    }
}
