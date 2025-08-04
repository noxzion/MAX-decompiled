package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.HandlerThread;
import one.me.aboutappsettings.AboutAppSettingsScreen;
import one.me.appearancesettings.AppearanceSettingsScreen;
import one.me.calls.ui.ui.settings.CallAdminSettingsScreen;
import one.me.calls.ui.ui.waitingroom.AdminWaitingRoomScreen;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.profile.screens.addadmins.AddChatAdminsScreen;
import one.me.profile.screens.addmembers.AddChatMembersScreen;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.messages.media.attaches.AudioAttachView;
import ru.ok.messages.media.audio.AudioListenView;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class m implements s16 {
    public final /* synthetic */ int a;

    public /* synthetic */ m(int i) {
        this.a = i;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        Object kccVar;
        Object kccVar2;
        switch (this.a) {
            case 0:
                int i = AboutAppSettingsScreen.c;
                return new v();
            case 1:
                k77[] k77VarArr = AddChatAdminsScreen.B0;
                return mnc.CHAT_INFO_ADD_ADMINISTRATOR;
            case 2:
                k77[] k77VarArr2 = AddChatMembersScreen.B0;
                return mnc.CHAT_INFO_ADD_PARTICIPANTS;
            case 3:
                k77[] k77VarArr3 = AdminWaitingRoomScreen.w0;
                return new sa(bh1.a.getAccessor().d(vx0.class), new m54());
            case 4:
                HandlerThread handlerThread = new HandlerThread("FrescoAnimationWorker");
                handlerThread.start();
                return new Handler(handlerThread.getLooper());
            case 5:
                return new dr9();
            case 6:
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                return paint;
            case 7:
                try {
                    kccVar = nne.a;
                    if (nne.b) {
                        kccVar = null;
                    }
                } catch (Throwable th) {
                    kccVar = new kcc(th);
                }
                return (nne) (kccVar instanceof kcc ? null : kccVar);
            case 8:
                op opVar = op.a;
                try {
                    kccVar2 = ((nne) op.d.getValue()) != null ? sne.a : null;
                } catch (Throwable th2) {
                    kccVar2 = new kcc(th2);
                }
                return (sne) (kccVar2 instanceof kcc ? null : kccVar2);
            case 9:
                k77[] k77VarArr4 = AppearanceSettingsScreen.Z;
                return mnc.SETTINGS_CHAT_DECORATION;
            case 10:
                k77[] k77VarArr5 = AppearanceSettingsScreen.Z;
                hq hqVar = hq.a;
                return new dr(hqVar.getAccessor().d(g2b.class), (j2b) hqVar.getAccessor().c(j2b.class), hqVar.getAccessor().d(Context.class), hqVar.getAccessor().d(xce.class), hqVar.getAccessor().d(p72.class), hqVar.getAccessor().d(rp8.class), hqVar.getAccessor().d(di3.class), hqVar.getAccessor().d(sw8.class), hqVar.getAccessor().d(pae.class));
            case 11:
                int i2 = AudioAttachView.A0;
                return (h30) ((o2a) vl.b()).getAccessor().c(h30.class);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                int i3 = AudioListenView.F0;
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(dh4.c().getDisplayMetrics().density * 12.0f);
                return gradientDrawable;
            case 13:
                return new ov6();
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new Path();
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                float f = 54;
                return new hbc(0.0f, a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density), 12);
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new Path();
            case LangUtils.HASH_SEED /* 17 */:
                return new Path();
            case 18:
                k77[] k77VarArr6 = xf0.y0;
                return Boolean.FALSE;
            case 19:
                return new p0b(12);
            case 20:
                return new l6b();
            case 21:
                return new byte[17408];
            case 22:
                k77[] k77VarArr7 = CallAdminSettingsScreen.x0;
                bh1 bh1Var = bh1.a;
                return new bz0(bh1Var.getAccessor().d(so1.class), bh1Var.b(), bh1Var.getAccessor().d(vx0.class), bh1Var.getAccessor().d(jb5.class), bh1Var.getAccessor().d(iq1.class));
            case 23:
                k77[] k77VarArr8 = CallAdminSettingsScreen.x0;
                return new qy0();
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                k77[] k77VarArr9 = CallAdminSettingsScreen.x0;
                return oed.a;
            case 25:
                float f2 = dh4.c().getDisplayMetrics().density * 40.0f;
                return new float[]{f2, f2, f2, f2, f2, f2, f2, f2};
            case 26:
                return new f21();
            case 27:
                return qda.a;
            case 28:
                int i4 = zz0.W0;
                return -231920335;
            default:
                float f3 = dh4.c().getDisplayMetrics().density * 40.0f;
                return new float[]{f3, f3, f3, f3, f3, f3, f3, f3};
        }
    }
}
