package defpackage;

import java.io.Serializable;
import ru.ok.messages.contacts.profile.ActContactAvatars;

/* loaded from: classes2.dex */
public final /* synthetic */ class y5 implements j6 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Serializable d;

    public /* synthetic */ y5(zo0 zo0Var, long j, ap0 ap0Var) {
        this.c = zo0Var;
        this.b = j;
        this.d = ap0Var;
    }

    @Override // defpackage.j6
    public final void run() {
        long j = this.b;
        Serializable serializable = this.d;
        Object obj = this.c;
        switch (this.a) {
            case 0:
                int i = ActContactAvatars.l1;
                String str = (String) serializable;
                ((di3) ((o2a) ((k93) ((ActContactAvatars) obj).O0.b)).getAccessor().c(di3.class)).d(j, str, str);
                break;
            default:
                zo0 zo0Var = (zo0) obj;
                zo0Var.getClass();
                ap0 ap0Var = (ap0) serializable;
                boolean zJ = ek8.J(ap0Var.a);
                bf5 bf5Var = zo0Var.a;
                if (!zJ) {
                    if (!lp.Q(((mg5) bf5Var).e(j), ap0Var)) {
                        udd.p("zo0", "Failed to store botCommands, chatId = %d", Long.valueOf(j));
                        break;
                    }
                } else {
                    try {
                        ((mg5) bf5Var).e(j).delete();
                        break;
                    } catch (Exception unused) {
                        udd.p("zo0", "deleteBotCommandsForChat: exception when delete botCommands for, chatId = %d", Long.valueOf(j));
                        return;
                    }
                }
                break;
        }
    }

    public /* synthetic */ y5(ActContactAvatars actContactAvatars, String str, long j) {
        this.c = actContactAvatars;
        this.d = str;
        this.b = j;
    }
}
