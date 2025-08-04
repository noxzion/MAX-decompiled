package defpackage;

import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.os.Looper;
import android.text.TextPaint;
import one.me.chats.forward.ForwardPickerScreen;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.folders.list.FoldersListScreen;
import one.me.inviteactions.invitebyphone.InviteByPhoneScreen;
import one.me.inviteactions.invitebyqr.InviteByQrBottomSheet;
import one.me.keyboardmedia.emoji.KeyboardEmojiWidget;
import one.me.keyboardmedia.stickers.KeyboardStickersWidget;
import one.me.login.inputname.InputNameScreen;
import one.me.login.inputphone.InputPhoneScreen;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class fs5 implements s16 {
    public final /* synthetic */ int a;

    public /* synthetic */ fs5(int i) {
        this.a = i;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        jue jueVar = jue.a;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = FoldersListScreen.Z;
                return mnc.SETTINGS_FOLDERS;
            case 1:
                k77[] k77VarArr2 = FoldersListScreen.Z;
                return new os5();
            case 2:
                k77[] k77VarArr3 = ForwardPickerScreen.M0;
                return qda.a;
            case 3:
                k77[] k77VarArr4 = ForwardPickerScreen.M0;
                return mnc.CHAT_FORWARD;
            case 4:
                k77[] k77VarArr5 = ForwardPickerScreen.M0;
                return jueVar;
            case 5:
                k77[] k77VarArr6 = ForwardPickerScreen.M0;
                return new u68(null, 15);
            case 6:
                return jueVar;
            case 7:
                return Looper.getMainLooper().getThread();
            case 8:
                return new p7c("width=\"(\\d+)", 0);
            case 9:
                return new p7c("height=\"(\\d+)", 0);
            case 10:
                Paint paint = new Paint();
                paint.setStyle(Paint.Style.FILL);
                return paint;
            case 11:
                return new TextPaint();
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                k77[] k77VarArr7 = xp6.N0;
                return jueVar;
            case 13:
                return new mq6();
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new bhd(false);
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new bhd(true);
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                k77[] k77VarArr8 = InputNameScreen.F0;
                return mnc.AUTH_EMPTY_PROFILE;
            case LangUtils.HASH_SEED /* 17 */:
                k77[] k77VarArr9 = InputPhoneScreen.I0;
                return mnc.AUTH_PHONE_LOGIN;
            case 18:
                k77[] k77VarArr10 = InputPhoneScreen.I0;
                ko7 ko7Var = ko7.a;
                ko7Var.getClass();
                return new ly6(new r7e(new ib7(5)), ko7Var.getAccessor().d(pae.class), ko7Var.getAccessor().d(ed3.class));
            case 19:
                return new bhd(false);
            case 20:
                return new bhd(true);
            case 21:
                k77[] k77VarArr11 = InviteByPhoneScreen.F0;
                return mnc.CONTACTS_SEARCH_BY_PHONE;
            case 22:
                k77[] k77VarArr12 = InviteByPhoneScreen.F0;
                return new r17();
            case 23:
                k77[] k77VarArr13 = InviteByPhoneScreen.F0;
                return new ak3(x07.a.getAccessor().d(xzc.class));
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                k77[] k77VarArr14 = InviteByQrBottomSheet.I0;
                return new w17();
            case 25:
                return new j1f(200L);
            case 26:
                return new j1f(200L);
            case 27:
                k77[] k77VarArr15 = KeyboardEmojiWidget.w0;
                t77 t77Var = t77.a;
                return new uv4(t77Var.getAccessor().d(gj.class), (ji) t77Var.getAccessor().c(ji.class), new c9(13, (wv4) t77Var.getAccessor().c(wv4.class)), (pae) t77Var.getAccessor().c(pae.class), (v2c) t77Var.getAccessor().d(v2c.class).getValue());
            case 28:
                k77[] k77VarArr16 = KeyboardStickersWidget.x0;
                t77 t77Var2 = t77.a;
                return new wed(t77Var2.getAccessor().d(zsd.class), t77Var2.getAccessor().d(lwd.class));
            default:
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(dh4.c().getDisplayMetrics().density * 10.0f);
                gradientDrawable.setShape(0);
                return gradientDrawable;
        }
    }
}
