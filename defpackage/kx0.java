package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import kotlin.NoWhenBranchMatchedException;
import one.me.android.MainActivity;
import ru.ok.android.externcalls.sdk.audio.MicrophoneManager;

/* loaded from: classes.dex */
public final class kx0 {
    public final t97 a;
    public final t97 b;
    public final t97 c;

    public kx0(t97 t97Var, t97 t97Var2, t97 t97Var3) {
        this.a = t97Var2;
        this.b = t97Var3;
        this.c = t97Var;
    }

    public final boolean a(Context context, Intent intent, String str) {
        udd.q("CallActionsProcessor", "handleCallNotificationActionIntent action=" + intent.getAction() + " from=" + str);
        String action = intent.getAction();
        if (action == null) {
            return false;
        }
        qz0 qz0Var = (qz0) z11.a.getAccessor().c(qz0.class);
        f91 f91VarA = lu7.a(action);
        if (f91VarA.equals(b91.a)) {
            Intent intent2 = new Intent(context, (Class<?>) MainActivity.class);
            intent2.setAction("action-open-call");
            intent2.setFlags(268435456);
            context.startActivity(intent2);
        } else {
            boolean zEquals = f91VarA.equals(w81.a);
            t97 t97Var = this.c;
            if (zEquals) {
                if (((qna) this.a.getValue()).b(qna.h)) {
                    ((ep1) ((so1) t97Var.getValue())).e();
                    Intent intent3 = new Intent(context, (Class<?>) MainActivity.class);
                    intent3.setAction("action-open-call");
                    intent3.setFlags(268435456);
                    context.startActivity(intent3);
                } else {
                    Bundle extras = intent.getExtras();
                    Intent intent4 = new Intent(context, (Class<?>) MainActivity.class);
                    intent4.setAction("action-open-incoming");
                    if (extras != null) {
                        intent4.putExtras(extras);
                    }
                    intent4.setFlags(268435456);
                    context.startActivity(intent4);
                }
            } else if (f91VarA.equals(z81.a)) {
                ((ep1) ((so1) t97Var.getValue())).v();
            } else if (f91VarA.equals(x81.a)) {
                iq1 iq1Var = (iq1) this.b.getValue();
                String str2 = ((ep1) ((so1) t97Var.getValue())).k().c;
                rz0 rz0Var = (rz0) qz0Var;
                int i = !rz0Var.d() ? 1 : 0;
                boolean z = ((ep1) ((so1) t97Var.getValue())).k().h;
                iq1Var.getClass();
                iq1.c(iq1Var, "AUDIO_ENABLED", str2, null, Integer.valueOf(i), null, null, z, 52);
                boolean z2 = !rz0Var.d();
                MicrophoneManager microphoneManagerC = rz0Var.c();
                if (microphoneManagerC != null) {
                    microphoneManagerC.setMicEnabled(z2);
                }
            } else if (f91VarA.equals(y81.a)) {
                ((ep1) ((so1) t97Var.getValue())).w(fe6.c);
            } else if (f91VarA.equals(c91.a)) {
                Bundle extras2 = intent.getExtras();
                Intent intent5 = new Intent(context, (Class<?>) MainActivity.class);
                intent5.setAction("action-open-incoming");
                if (extras2 != null) {
                    intent5.putExtras(extras2);
                }
                intent5.setFlags(268435456);
                context.startActivity(intent5);
            } else if (f91VarA.equals(a91.a)) {
                Bundle extras3 = intent.getExtras();
                Intent intent6 = new Intent(context, (Class<?>) MainActivity.class);
                intent6.setAction("action-join-link");
                if (extras3 != null) {
                    intent6.putExtras(extras3);
                }
                intent6.setFlags(268435456);
                context.startActivity(intent6);
            } else {
                if (!f91VarA.equals(d91.a)) {
                    if (f91VarA.equals(e91.a)) {
                        return false;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                Bundle extras4 = intent.getExtras();
                Intent intent7 = new Intent(context, (Class<?>) MainActivity.class);
                intent7.setAction("action-rate-call");
                if (extras4 != null) {
                    intent7.putExtras(extras4);
                }
                intent7.setFlags(268435456);
                context.startActivity(intent7);
            }
        }
        return true;
    }
}
