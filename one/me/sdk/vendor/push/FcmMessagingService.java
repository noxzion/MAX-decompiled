package one.me.sdk.vendor.push;

import android.os.Bundle;
import com.google.firebase.messaging.FirebaseMessagingService;
import defpackage.bd;
import defpackage.dbe;
import defpackage.ebe;
import defpackage.f03;
import defpackage.gy9;
import defpackage.lqc;
import defpackage.pk;
import defpackage.udd;
import defpackage.v29;
import defpackage.v8c;
import defpackage.xs7;
import defpackage.y0f;
import defpackage.yr;
import defpackage.zy9;
import java.util.Objects;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lone/me/sdk/vendor/push/FcmMessagingService;", "", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "<init>", "()V", "google_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class FcmMessagingService extends FirebaseMessagingService {
    public final String w0 = "FCM";

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void c() {
        udd.q(this.w0, "onDeletedMessages");
        ebe ebeVar = (ebe) ((v29) y0f.a.getAccessor().c(v29.class));
        udd.q(ebeVar.i, "onDeletedMessages");
        ebeVar.a().a().f(false, true);
        ((bd) ebeVar.c.getValue()).f("FCM_ON_DELETED_MESSAGES");
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void d(v8c v8cVar) throws NumberFormatException {
        long jLongValue;
        udd.q(this.w0, "onMessageReceived");
        v29 v29Var = (v29) y0f.a.getAccessor().c(v29.class);
        yr yrVar = v8cVar.b;
        Bundle bundle = v8cVar.a;
        if (yrVar == null) {
            yr yrVar2 = new yr(0);
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals("from") && !str.equals("message_type") && !str.equals("collapse_key")) {
                        yrVar2.put(str, str2);
                    }
                }
            }
            v8cVar.b = yrVar2;
        }
        yr yrVar3 = v8cVar.b;
        Object obj2 = bundle.get("google.sent_time");
        if (obj2 instanceof Long) {
            jLongValue = ((Long) obj2).longValue();
        } else if (obj2 instanceof String) {
            try {
                jLongValue = Long.parseLong((String) obj2);
            } catch (NumberFormatException unused) {
                Objects.toString(obj2);
            }
        } else {
            jLongValue = 0;
        }
        ebe ebeVar = (ebe) v29Var;
        xs7.E(ebeVar.h, null, null, new dbe(yrVar3, ebeVar, jLongValue, null), 3);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void e(String str) {
        udd.q(this.w0, "onNewToken");
        ebe ebeVar = (ebe) ((v29) y0f.a.getAccessor().c(v29.class));
        ((lqc) ((f03) ebeVar.d.getValue())).l("user.fcmToken", str);
        if (str.length() <= 0 || !((zy9) ebeVar.e.getValue()).d()) {
            return;
        }
        ((gy9) ((pk) ebeVar.f.getValue())).s();
    }
}
