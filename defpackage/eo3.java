package defpackage;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import java.util.Arrays;
import one.me.startconversation.chattitleicon.ChatTitleIconScreen;
import org.apache.http.protocol.HTTP;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes.dex */
public final /* synthetic */ class eo3 implements i34 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eo3(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.i34
    public final Object a() {
        switch (this.a) {
            case 0:
                final ho3 ho3Var = (ho3) this.b;
                return new e8() { // from class: fo3
                    @Override // defpackage.e8
                    public final void a(sgc sgcVar) {
                        ho3 ho3Var2 = ho3Var;
                        try {
                            Activity activityC = jjd.C(sgcVar);
                            stf stfVar = new stf(activityC);
                            String string = ((vqc) ((xzc) ho3Var2.b.getValue())).g.getString("invite-header", null);
                            if (string == null) {
                                string = activityC.getString(whc.v);
                            }
                            stfVar.c = string;
                            ((Intent) stfVar.b).setType(HTTP.PLAIN_TEXT_TYPE);
                            vqc vqcVar = (vqc) ((xzc) ho3Var2.b.getValue());
                            String string2 = vqcVar.g.getString("invite-long", null);
                            if (string2 == null) {
                                string2 = String.format(activityC.getString(whc.C), Arrays.copyOf(new Object[]{vqcVar.q(PmsKey.f47invitelink, "https://max.ru")}, 1));
                            }
                            stfVar.L(string2);
                            stfVar.M();
                        } catch (ActivityNotFoundException unused) {
                            udd.s("ContactsDeepLinkFactory", "shareInvite: failed, no activity found", null);
                        }
                    }
                };
            default:
                return new ChatTitleIconScreen((long[]) this.b, kpd.c);
        }
    }
}
