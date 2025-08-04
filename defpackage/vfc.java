package defpackage;

import android.app.Application;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.animation.AccelerateDecelerateInterpolator;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.devmenu.server.ServerHostBottomSheet;
import one.me.devmenu.server.ServerPortBottomSheet;
import one.me.settings.SettingsListScreen;
import one.me.settings.privacy.ui.SettingMediaScreen;
import one.me.settings.privacy.ui.blacklist.SettingsBlacklistScreen;
import one.me.settings.privacy.ui.pincode.SetupPinCodeScreen;
import one.me.sharedata.ShareDataPickerScreen;
import one.me.startconversation.StartConversationScreen;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.messages.scheduled.ScheduledSendPickerDialogFragment;
import ru.ok.tamtam.messages.scheduled.ScheduledSendPickerViewModel;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class vfc implements s16 {
    public final /* synthetic */ int a;

    public /* synthetic */ vfc(int i) {
        this.a = i;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return new ShapeDrawable(new OvalShape());
            case 1:
                return new dmc();
            case 2:
                k77[] k77VarArr = ScheduledSendPickerViewModel.p;
                return z3d.C(0);
            case 3:
                k77[] k77VarArr2 = ScheduledSendPickerViewModel.p;
                return z3d.G(0);
            case 4:
                return Long.valueOf(TimeUnit.SECONDS.toSeconds(1L));
            case 5:
                AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = zoc.B0;
                return jue.a;
            case 6:
                return Pattern.compile("^([0-9]+)X([0-9]+)");
            case 7:
                return new xbb(l8a.G, null, 6);
            case 8:
                k77[] k77VarArr3 = ServerHostBottomSheet.K0;
                return new kk6();
            case 9:
                k77[] k77VarArr4 = ServerPortBottomSheet.F0;
                return new f1b();
            case 10:
                k77[] k77VarArr5 = SettingMediaScreen.Y;
                return mnc.SETTINGS_MEDIA;
            case 11:
                k77[] k77VarArr6 = SettingMediaScreen.Y;
                f8d f8dVar = f8d.a;
                return new i5d(f8dVar.getAccessor().d(pae.class), f8dVar.getAccessor().d(qpc.class), f8dVar.getAccessor().d(rj.class));
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                k77[] k77VarArr7 = SettingsBlacklistScreen.Z;
                y8d y8dVar = y8d.a;
                return new k6d(new ao0(y8dVar.getAccessor().d(tt0.class), y8dVar.b()));
            case 13:
                return new j1f(300L);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new j1f(300L);
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return Collections.singletonList(f4d.B0);
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return Collections.singletonList(f4d.o);
            case LangUtils.HASH_SEED /* 17 */:
                return Collections.singletonList(f4d.C0);
            case 18:
                lg7 lg7VarC = hwf.c();
                lg7VarC.add(f4d.z0);
                lg7VarC.add(f4d.A0);
                return hwf.a(lg7VarC);
            case 19:
                lg7 lg7VarC2 = hwf.c();
                lg7VarC2.add(f4d.x0);
                lg7VarC2.add(f4d.y0);
                return hwf.a(lg7VarC2);
            case 20:
                k77[] k77VarArr8 = SettingsListScreen.D0;
                s7d s7dVar = s7d.a;
                return new v4d(s7dVar.getAccessor().d(g2b.class), s7dVar.getAccessor().d(pbe.class), (q0a) s7dVar.getAccessor().c(q0a.class), (w76) s7dVar.getAccessor().c(w76.class), (sab) s7dVar.getAccessor().c(sab.class), s7dVar.getAccessor().d(pae.class), s7dVar.getAccessor().d(qna.class), s7dVar.getAccessor().d(Application.class), s7dVar.getAccessor().d(mg5.class), s7dVar.getAccessor().d(pk.class), (ap3) s7dVar.getAccessor().d(ap3.class).getValue(), s7dVar.getAccessor().d(bv2.class));
            case 21:
                int i = SetupPinCodeScreen.o;
                return new y9d();
            case 22:
                k77[] k77VarArr9 = ShareDataPickerScreen.H0;
                return new u68(null, 15);
            case 23:
                return p23.B("", "Нажмите еще раз чтобы увидеть анекдот", "\"Едет отец с сыном на девятке. Перевернулись. Дальше едут на шестерке.\"", "Анекдотов больше нет :c");
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return iu7.o;
            case 25:
                return new ConcurrentHashMap();
            case 26:
                return new AccelerateDecelerateInterpolator();
            case 27:
                k77[] k77VarArr10 = StartConversationScreen.L0;
                return mnc.CREATE_CHAT;
            case 28:
                k77[] k77VarArr11 = StartConversationScreen.L0;
                return ipd.a.b();
            default:
                k77[] k77VarArr12 = StartConversationScreen.L0;
                return new ak3(new r7e(new vfc(28)));
        }
    }

    public /* synthetic */ vfc(ScheduledSendPickerDialogFragment scheduledSendPickerDialogFragment) {
        this.a = 1;
    }
}
