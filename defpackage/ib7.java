package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.media.MediaMetadataRetriever;
import one.me.android.deeplink.LinkInterceptorWidget;
import one.me.chatscreen.mediabar.MediaBarWidget;
import one.me.chatscreen.mediabar.permission.MediaBarPermissionWidget;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.devmenu.logsviewer.LogsViewerScreen;
import one.me.login.LoginScreen;
import one.me.mediapicker.MediaPickerScreen;
import one.me.messages.settings.MessagesSettingsScreen;
import one.me.sdk.messagewrite.MessageWriteWidget;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class ib7 implements s16 {
    public final /* synthetic */ int a;

    public /* synthetic */ ib7(int i) {
        this.a = i;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        byte b = 0;
        int i = 1;
        switch (this.a) {
            case 0:
                return ((hz3) ((a04) nqc.a.getAccessor().c(a04.class))).g;
            case 1:
                return y0f.a.c();
            case 2:
                int i2 = LinkInterceptorWidget.o;
                return (ff7) o2a.a.getAccessor().c(ff7.class);
            case 3:
                return new MediaMetadataRetriever();
            case 4:
                ko7 ko7Var = ko7.a;
                return new gp7(ko7Var.getAccessor().d(yy9.class), ko7Var.getAccessor().d(f03.class), ko7Var.getAccessor().d(zy9.class), ko7Var.getAccessor().d(pva.class), ko7Var.getAccessor().d(bp7.class), ko7Var.getAccessor().d(wo7.class), ko7Var.getAccessor().d(ap3.class));
            case 5:
                ko7 ko7Var2 = ko7.a;
                return new h70(ko7Var2.getAccessor().d(bd.class), ko7Var2.getAccessor().d(yy9.class));
            case 6:
                ko7 ko7Var3 = ko7.a;
                return new e70(ko7Var3.getAccessor().d(bd.class), ko7Var3.getAccessor().d(yy9.class));
            case 7:
                return new a70(ko7.a.getAccessor().d(yy9.class));
            case 8:
                k77[] k77VarArr = LoginScreen.c;
                return new hp7(ko7.a.getAccessor().d(qna.class));
            case 9:
                return new q75(150L);
            case 10:
                return new q75(150L);
            case 11:
                k77[] k77VarArr2 = LogsViewerScreen.Y;
                sp7 sp7Var = sp7.a;
                return new kq7((i6a) sp7Var.getAccessor().c(i6a.class), (pae) sp7Var.getAccessor().c(pae.class));
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                k77[] k77VarArr3 = ry7.O0;
                return jue.a;
            case 13:
                k77[] k77VarArr4 = MediaBarPermissionWidget.Z;
                return new gz7();
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                k77[] k77VarArr5 = MediaBarWidget.h1;
                sl2 sl2Var = sl2.a;
                return new ykb(new v2b((knc) sl2Var.getAccessor().c(knc.class), ((n3a) sl2Var.getDispatchers()).b(), b == true ? 1 : 0, 4), new lkc((knc) sl2Var.getAccessor().c(knc.class), ((n3a) sl2Var.getDispatchers()).b()), (wk7) sl2Var.getAccessor().c(wk7.class), (bf5) sl2Var.getAccessor().c(bf5.class), (knc) sl2Var.getAccessor().c(knc.class), (u98) sl2Var.getAccessor().c(u98.class), sl2Var.getDispatchers());
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                k77[] k77VarArr6 = MediaBarWidget.h1;
                return new vg8();
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                k77[] k77VarArr7 = MediaBarWidget.h1;
                return new qvc((gl7) sl2.a.getAccessor().c(gl7.class), new evc(false, true));
            case LangUtils.HASH_SEED /* 17 */:
                return new Matrix();
            case 18:
                return new Path();
            case 19:
                return new byte[131072];
            case 20:
                k77[] k77VarArr8 = MediaPickerScreen.F0;
                return mnc.AVATAR_PICKER_GALLERY;
            case 21:
                k77[] k77VarArr9 = MediaPickerScreen.F0;
                return new f56(new ib7(22));
            case 22:
                k77[] k77VarArr10 = MediaPickerScreen.F0;
                return Boolean.FALSE;
            case 23:
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setDither(true);
                return paint;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                hw4 hw4Var = hw4.a;
                return new tj5(3, new bi8(hw4Var, hw4Var));
            case 25:
                float[] fArr = new float[8];
                for (int i3 = 0; i3 < 8; i3++) {
                    fArr[i3] = dh4.c().getDisplayMetrics().density * 16.0f;
                }
                return fArr;
            case 26:
                return new ac3(i);
            case 27:
                return new eg6();
            case 28:
                k77[] k77VarArr11 = MessageWriteWidget.J0;
                return qda.a;
            default:
                k77[] k77VarArr12 = MessagesSettingsScreen.Y;
                return mnc.SETTINGS_MESSAGES;
        }
    }
}
