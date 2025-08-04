package defpackage;

import android.content.res.ColorStateList;
import android.view.View;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.appbar.MaterialToolbar;
import ru.ok.tamtam.messages.scheduled.DateTimePicker;
import ru.ok.utils.widgets.LongRoundedTitleSubtitleButton;

/* loaded from: classes2.dex */
public final class dmc extends b75 {
    public static final /* synthetic */ k77[] x0;
    public final jg8 c = a(brb.toolbar);
    public final jg8 o = a(brb.date_time_picker);
    public final jg8 X = a(brb.date_picker_divider);
    public final jg8 Y = a(brb.send_with_notification_checkbox);
    public final jg8 Z = a(brb.send_button);
    public final jg8 w0 = a(brb.set_correct_time);

    static {
        khb khbVar = new khb(dmc.class, "toolbar", "getToolbar()Lcom/google/android/material/appbar/MaterialToolbar;", 0);
        n7c n7cVar = m7c.a;
        x0 = new k77[]{khbVar, wn6.e(n7cVar, dmc.class, "dateTimePicker", "getDateTimePicker()Lru/ok/tamtam/messages/scheduled/DateTimePicker;", 0), wn6.f(dmc.class, "datePickerDivider", "getDatePickerDivider()Landroid/view/View;", 0, n7cVar), wn6.f(dmc.class, "notificationCheckbox", "getNotificationCheckbox()Landroidx/appcompat/widget/AppCompatCheckBox;", 0, n7cVar), wn6.f(dmc.class, "sendButton", "getSendButton()Lru/ok/utils/widgets/LongRoundedTitleSubtitleButton;", 0, n7cVar), wn6.f(dmc.class, "setCorrectTimeTextView", "getSetCorrectTimeTextView()Landroidx/appcompat/widget/AppCompatTextView;", 0, n7cVar)};
    }

    public final DateTimePicker b() {
        return (DateTimePicker) this.o.T0(this, x0[1]);
    }

    public final LongRoundedTitleSubtitleButton c() {
        return (LongRoundedTitleSubtitleButton) this.Z.T0(this, x0[4]);
    }

    @Override // defpackage.ade
    public final void z(wce wceVar) {
        k77[] k77VarArr = x0;
        ((View) this.X.T0(this, k77VarArr[2])).setBackgroundColor(wceVar.K);
        MaterialToolbar materialToolbar = (MaterialToolbar) this.c.T0(this, k77VarArr[0]);
        int i = wceVar.w;
        materialToolbar.setTitleTextColor(i);
        materialToolbar.setNavigationIconTint(i);
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) this.Y.T0(this, k77VarArr[3]);
        int i2 = wceVar.k;
        appCompatCheckBox.setHighlightColor(i2);
        appCompatCheckBox.setButtonTintList(ColorStateList.valueOf(i2));
        appCompatCheckBox.setTextColor(i);
        js.a(wceVar, c(), a24.X(42 * dh4.c().getDisplayMetrics().density));
        ((AppCompatTextView) this.w0.T0(this, k77VarArr[5])).setTextColor(wceVar.y);
    }
}
