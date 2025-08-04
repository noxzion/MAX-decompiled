package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.Collections;
import one.me.android.OneMeApplication;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.settings.SettingsListScreen;
import one.me.stickersshowcase.StickersShowcaseScreen;
import one.me.webapp.rootscreen.WebAppRootScreen;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.messages.settings.ActSettings;
import ru.ok.tamtam.errors.TamErrorException;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class u1c implements u16 {
    public final /* synthetic */ int a;

    public /* synthetic */ u1c(int i) {
        this.a = i;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        jue jueVar = jue.a;
        switch (this.a) {
            case 0:
                ((pda) obj).getIcon();
                return new a1f(-1, -16745729);
            case 1:
                return r1g.l(((TamErrorException) obj).a);
            case 2:
                ((y52) obj).h = null;
                return jueVar;
            case 3:
                return Integer.valueOf(((pda) obj).getText().f);
            case 4:
                return Integer.valueOf(((pda) obj).b().f);
            case 5:
                uxc uxcVar = new uxc((Context) obj);
                uxcVar.setId(a7a.J);
                uxcVar.setWillNotDraw(false);
                return uxcVar;
            case 6:
                return new a1f(0, ((pda) obj).a().a(true).b.g);
            case 7:
                Context context = (Context) obj;
                int i = yqb.setting_media_caching;
                int i2 = ActSettings.Z0;
                Intent intent = new Intent(context, (Class<?>) ActSettings.class);
                intent.putExtra("ru.ok.tamtam.extra.SETTING_ID", i);
                intent.putExtra("ru.ok.tamtam.extra.SHOW_PUSH_ALERT", false);
                context.startActivity(intent);
                return jueVar;
            case 8:
                k77[] k77VarArr = SettingsListScreen.D0;
                w7d.c.P1().b(":invite/qr", null);
                return jueVar;
            case 9:
                return Boolean.valueOf(((tf3) obj).w());
            case 10:
                k77[] k77VarArr2 = StickersShowcaseScreen.z0;
                ixd.c.P1().b(":stickers/settings", null);
                return jueVar;
            case 11:
                k77[] k77VarArr3 = lyd.F0;
                return Boolean.TRUE;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                ijd ijdVar = (ijd) obj;
                xy2 xy2VarA = m7c.a(x97.class);
                ijdVar.getClass();
                String canonicalName = xy2VarA.a().getCanonicalName();
                ArrayList arrayList = ijdVar.a;
                if (canonicalName != null) {
                    arrayList.add(Collections.singletonList(canonicalName));
                }
                arrayList.add(Collections.singletonList("leakcanary.internal.LeakCanaryFileProvider"));
                ijdVar.a(m7c.a(am7.class), m7c.a(d8.class));
                ijdVar.a(m7c.a(OneMeApplication.class), m7c.a(Typeface.class));
                return jueVar;
            case 13:
                ijd ijdVar2 = (ijd) obj;
                xy2 xy2VarA2 = m7c.a(jj7.class);
                ijdVar2.getClass();
                String canonicalName2 = xy2VarA2.a().getCanonicalName();
                if (canonicalName2 != null) {
                    ijdVar2.a.add(Collections.singletonList(canonicalName2));
                }
                return jueVar;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                CharSequence charSequence = ((e2e) obj).e;
                return Boolean.valueOf(!(charSequence == null || charSequence.length() == 0));
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return ((prc) obj).X;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return ((km3) obj).a();
            case LangUtils.HASH_SEED /* 17 */:
                CharSequence charSequence2 = ((e2e) obj).e;
                return Boolean.valueOf(!(charSequence2 == null || charSequence2.length() == 0));
            case 18:
                ((pda) obj).getText();
                return -16745729;
            case 19:
                yde ydeVar = (yde) obj;
                return "t=" + ydeVar.a + ", c=" + ydeVar.b;
            case 20:
                return Integer.valueOf(((pda) obj).getText().d);
            case 21:
                return Long.valueOf(System.nanoTime());
            case 22:
                return Long.valueOf(((vo8) obj).k());
            case 23:
                return Long.valueOf(((vo8) obj).b);
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return ((vo8) obj).z0;
            case 25:
                return Long.valueOf(((ym8) obj).a);
            case 26:
                return ((bh2) obj).a.toString();
            case 27:
                f9f f9fVar = new f9f((Context) obj);
                f9fVar.setVisibility(8);
                f9fVar.setAlpha(0.0f);
                return f9fVar;
            case 28:
                return String.valueOf(((y8f) obj).b);
            default:
                k77[] k77VarArr4 = WebAppRootScreen.K0;
                ((pda) obj).getIcon();
                return new a1f(-1, -16745729);
        }
    }
}
