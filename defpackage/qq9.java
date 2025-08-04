package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.Continuation;
import one.me.android.OneMeApplication;
import one.me.chats.picker.PickerChatsTabWidget;
import one.me.chats.picker.chats.PickerChatsTabWidget2;
import one.me.chats.picker.contacts.PickerContactsListWidget;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.notifications.settings.NotificationsSettingsScreen;
import one.me.notifications.settings.screens.other.OtherNotificationsSettingsScreen;
import one.me.profile.ProfileScreen;
import one.me.profile.screens.invite.ProfileInviteScreen;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class qq9 implements u16 {
    public final /* synthetic */ int a;

    public /* synthetic */ qq9() {
        this.a = 8;
        mfc mfcVar = mfc.a;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        s59 s59Var = km4.y0;
        int i = 3;
        int i2 = 4;
        Continuation continuation = null;
        jue jueVar = jue.a;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = NotificationsSettingsScreen.z0;
                lp9.c.P1().d();
                return jueVar;
            case 1:
                int i3 = OneMeApplication.w0;
                return Boolean.FALSE;
            case 2:
                gy7 gy7Var = (gy7) obj;
                int i4 = OneMeApplication.w0;
                return "    " + gy7Var.a + ": executing=" + gy7Var.o.toMillis(gy7Var.c) + "ms";
            case 3:
                gy7 gy7Var2 = (gy7) obj;
                int i5 = OneMeApplication.w0;
                return "    " + gy7Var2.a + ": waiting=" + gy7Var2.o.toMillis(gy7Var2.b) + "ms";
            case 4:
                gy7 gy7Var3 = (gy7) obj;
                int i6 = OneMeApplication.w0;
                TimeUnit timeUnit = gy7Var3.o;
                return "    " + gy7Var3.a + ": executing=" + timeUnit.toMillis(gy7Var3.c) + "ms, waiting=" + timeUnit.toMillis(gy7Var3.b);
            case 5:
                int iIntValue = ((Integer) obj).intValue();
                return Integer.valueOf(iIntValue != 0 ? iIntValue != 1 ? 10 : 15 : 18);
            case 6:
                return uc9.a();
            case 7:
                View view = (View) obj;
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                if (viewGroup != null) {
                    if (viewGroup.getChildCount() == 0) {
                        viewGroup = null;
                    }
                    if (viewGroup != null) {
                        return new es(8, viewGroup);
                    }
                }
                return null;
            case 8:
                View view2 = (View) obj;
                if (view2 instanceof ViewGroup) {
                    ((ViewGroup) view2).setOnHierarchyChangeListener(mfc.a);
                }
                return Boolean.TRUE;
            case 9:
                k77[] k77VarArr2 = x4a.p;
                return jueVar;
            case 10:
                ((pda) obj).getText();
                return -16745729;
            case 11:
                return Integer.valueOf(26 - ((((Integer) obj).intValue() + 1) * 4));
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                ((pda) obj).getText();
                return -16745729;
            case 13:
                return ((ii3) obj).a();
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                k77[] k77VarArr3 = OtherNotificationsSettingsScreen.Y;
                lp9.c.P1().d();
                return jueVar;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return ((pi2) obj).G0;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                k77[] k77VarArr4 = PickerChatsTabWidget.z0;
                return Boolean.FALSE;
            case LangUtils.HASH_SEED /* 17 */:
                k77[] k77VarArr5 = PickerChatsTabWidget2.C0;
                return Boolean.FALSE;
            case 18:
                ((Integer) obj).getClass();
                k77[] k77VarArr6 = PickerContactsListWidget.C0;
                return Boolean.FALSE;
            case 19:
                return hrd.a(null);
            case 20:
                k77[] k77VarArr7 = ProfileInviteScreen.Y;
                kdb.c.f2();
                return jueVar;
            case 21:
                return Integer.valueOf(((pda) obj).getText().f);
            case 22:
                Toolbar toolbar = (Toolbar) obj;
                k77[] k77VarArr8 = ProfileScreen.H0;
                nea neaVar = new nea(toolbar.getContext(), 6);
                neaVar.setId(j8a.j1);
                neaVar.setForm(fea.a);
                neaVar.setTextShimmerEnabled(false);
                neaVar.setLeftActions(new vda(new qq9(25)));
                float f = 6;
                neaVar.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f), neaVar.getPaddingTop(), a24.X(f * dh4.c().getDisplayMetrics().density), neaVar.getPaddingBottom());
                toolbar.addView(neaVar);
                return jueVar;
            case 23:
                LinearLayout linearLayout = (LinearLayout) obj;
                k77[] k77VarArr9 = ProfileScreen.H0;
                View mz9Var = new mz9(linearLayout.getContext());
                mz9Var.setId(j8a.d1);
                float f2 = 96;
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density));
                layoutParams.gravity = 1;
                layoutParams.topMargin = a24.X(8 * dh4.c().getDisplayMetrics().density);
                mz9Var.setLayoutParams(layoutParams);
                linearLayout.addView(mz9Var);
                TextView textView = new TextView(linearLayout.getContext());
                textView.setId(j8a.h1);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                float f3 = 20;
                layoutParams2.leftMargin = a24.X(dh4.c().getDisplayMetrics().density * f3);
                layoutParams2.rightMargin = a24.X(f3 * dh4.c().getDisplayMetrics().density);
                layoutParams2.topMargin = a24.X(16 * dh4.c().getDisplayMetrics().density);
                layoutParams2.gravity = 1;
                textView.setLayoutParams(layoutParams2);
                textView.setMaxLines(3);
                textView.setGravity(1);
                nte.x.b(textView, yq4.b);
                textView.setTextColor(s59Var.r(textView).getText().e);
                linearLayout.addView(textView);
                qq9 qq9Var = new qq9(24);
                LinearLayout linearLayout2 = new LinearLayout(linearLayout.getContext());
                linearLayout2.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                float f4 = 12;
                linearLayout2.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f4), a24.X(4 * dh4.c().getDisplayMetrics().density), a24.X(f4 * dh4.c().getDisplayMetrics().density), linearLayout2.getPaddingBottom());
                linearLayout2.setOrientation(0);
                linearLayout2.setBackground(null);
                linearLayout2.setGravity(1);
                qq9Var.invoke(linearLayout2);
                linearLayout.addView(linearLayout2);
                return jueVar;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                LinearLayout linearLayout3 = (LinearLayout) obj;
                k77[] k77VarArr10 = ProfileScreen.H0;
                AppCompatTextView appCompatTextView = new AppCompatTextView(linearLayout3.getContext(), null);
                appCompatTextView.setId(j8a.U);
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                float f5 = 20;
                layoutParams3.leftMargin = a24.X(dh4.c().getDisplayMetrics().density * f5);
                appCompatTextView.setLayoutParams(layoutParams3);
                appCompatTextView.setGravity(1);
                nge ngeVar = nte.m;
                ngeVar.b(appCompatTextView, yq4.b);
                urd.B(new f85(i, continuation, 5), appCompatTextView);
                appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                appCompatTextView.setMaxLines(1);
                linearLayout3.addView(appCompatTextView);
                AppCompatTextView appCompatTextView2 = new AppCompatTextView(linearLayout3.getContext(), null);
                appCompatTextView2.setId(j8a.E);
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
                float f6 = 4;
                layoutParams4.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f6));
                layoutParams4.setMarginEnd(a24.X(f6 * dh4.c().getDisplayMetrics().density));
                appCompatTextView2.setLayoutParams(layoutParams4);
                appCompatTextView2.setText("·");
                appCompatTextView2.setGravity(1);
                ngeVar.b(appCompatTextView2, yq4.b);
                urd.B(new f85(i, continuation, i2), appCompatTextView2);
                linearLayout3.addView(appCompatTextView2);
                TextView textView2 = new TextView(linearLayout3.getContext());
                textView2.setId(j8a.g1);
                LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams5.rightMargin = a24.X(f5 * dh4.c().getDisplayMetrics().density);
                textView2.setLayoutParams(layoutParams5);
                textView2.setGravity(1);
                nte.o.b(textView2, yq4.b);
                textView2.setTextColor(s59Var.r(textView2).getText().f);
                linearLayout3.addView(textView2);
                return jueVar;
            case 25:
                k77[] k77VarArr11 = ProfileScreen.H0;
                kdb.c.f2();
                return jueVar;
            case 26:
                k77[] k77VarArr12 = ProfileScreen.H0;
                ((pda) obj).getIcon();
                return new a1f(-1, -16745729);
            case 27:
                k77[] k77VarArr13 = ProfileScreen.H0;
                ((pda) obj).getIcon();
                return new a1f(-1, -16745729);
            case 28:
                return new xyb((Context) obj);
            default:
                return String.valueOf(obj);
        }
    }

    public /* synthetic */ qq9(int i) {
        this.a = i;
    }
}
