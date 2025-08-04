package defpackage;

import android.content.res.Resources;
import android.graphics.Paint;
import android.os.Looper;
import android.text.BoringLayout;
import androidx.work.WorkRequest;
import java.lang.reflect.Field;
import java.security.MessageDigest;
import java.util.EnumMap;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import one.me.android.externalcallback.ExternalCallbackWidget;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.contactlist.ContactListWidget;
import one.me.notifications.settings.screens.dialog.DialogNotificationsSettingsScreen;
import one.me.settings.privacy.ui.pincode.EnterPinCodeScreen;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class xd3 implements s16 {
    public final /* synthetic */ int a;

    public /* synthetic */ xd3(int i) {
        this.a = i;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        Object kccVar;
        jue jueVar = jue.a;
        switch (this.a) {
            case 0:
                wia wiaVar = new wia(wd3.b, new long[]{60000, 80000});
                wia wiaVar2 = new wia(wd3.o, new long[]{60000, 80000});
                wia wiaVar3 = new wia(wd3.X, new long[]{15000, 20000, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, 40000, 50000, 60000, 80000});
                wd3 wd3Var = wd3.c;
                long[] jArr = xy6.c;
                wia[] wiaVarArr = {wiaVar, wiaVar2, wiaVar3, new wia(wd3Var, jArr), new wia(wd3.Y, jArr)};
                EnumMap enumMap = new EnumMap(wd3.class);
                for (int i = 0; i < 5; i++) {
                    wia wiaVar4 = wiaVarArr[i];
                    enumMap.put((EnumMap) wiaVar4.a, (Enum) wiaVar4.b);
                }
                return enumMap;
            case 1:
                z7b z7bVar = z7b.a;
                return new rw2(z7bVar.getAccessor().d(d8a.class), z7bVar.getAccessor().d(g15.class));
            case 2:
                return (p8b) z7b.a.getAccessor().c(p8b.class);
            case 3:
                return new w86(z7b.a.getAccessor().d(d8a.class));
            case 4:
                k77[] k77VarArr = ContactListWidget.S0;
                t97 t97Var = mqc.a;
                return new ak3(nqc.a.getAccessor().d(xzc.class));
            case 5:
                return new l6b();
            case 6:
                return new q5b();
            case 7:
                return Boolean.FALSE;
            case 8:
                k77[] k77VarArr2 = vq3.o;
                return jueVar;
            case 9:
                return new hge(c7a.g);
            case 10:
                return new hge(c7a.h);
            case 11:
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setDither(true);
                return paint;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                BoringLayout.Metrics metrics = new BoringLayout.Metrics();
                h04.I0.getFontMetricsInt(metrics);
                return metrics;
            case 13:
                try {
                    Field declaredField = Looper.class.getDeclaredField("sThreadLocal");
                    declaredField.setAccessible(true);
                    return (ThreadLocal) declaredField.get(null);
                } catch (Throwable unused) {
                    return null;
                }
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new cg4();
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                int i2 = gg4.w0;
                return jueVar;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                k77[] k77VarArr3 = DialogNotificationsSettingsScreen.Y;
                return new ng4();
            case LangUtils.HASH_SEED /* 17 */:
                return Resources.getSystem();
            case 18:
                return icd.a(1, 1, 2);
            case 19:
                return Long.valueOf(TimeUnit.SECONDS.toSeconds(1L));
            case 20:
                return new ur4();
            case 21:
                return new ds4();
            case 22:
                try {
                    kccVar = MessageDigest.getInstance("SHA-256");
                } catch (Throwable th) {
                    kccVar = new kcc(th);
                }
                return (MessageDigest) (kccVar instanceof kcc ? null : kccVar);
            case 23:
                k77[] k77VarArr4 = EnterPinCodeScreen.X;
                return new iz4();
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                int i3 = ExternalCallbackWidget.F0;
                return new m65();
            case 25:
                int i4 = ExternalCallbackWidget.F0;
                ov6 ov6Var = new ov6();
                int iX = a24.X(44 * dh4.c().getDisplayMetrics().density);
                ov6Var.setBounds(0, 0, iX, iX);
                return ov6Var;
            case 26:
                k77[] k77VarArr5 = wd5.f;
                return ha6.a;
            case 27:
                return new Paint(1);
            case 28:
                return new eu3(dh4.c().getDisplayMetrics().density * 12.0f);
            default:
                return new WeakHashMap(1);
        }
    }
}
