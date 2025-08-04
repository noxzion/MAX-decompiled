package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;

/* loaded from: classes.dex */
public final class zn9 extends io9 {
    public final int e;
    public final wna f;
    public final PendingIntent g;
    public final PendingIntent h;
    public final PendingIntent i;

    public zn9(int i, wna wnaVar, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3) {
        if (TextUtils.isEmpty(wnaVar.a)) {
            throw new IllegalArgumentException("person must have a non-empty a name");
        }
        this.e = i;
        this.f = wnaVar;
        this.g = pendingIntent3;
        this.h = pendingIntent2;
        this.i = pendingIntent;
    }

    @Override // defpackage.io9
    public final void a(Bundle bundle) {
        super.a(bundle);
        bundle.putInt("android.callType", this.e);
        bundle.putBoolean("android.callIsVideo", false);
        wna wnaVar = this.f;
        if (wnaVar != null) {
            bundle.putParcelable("android.callPerson", xn9.b(vna.b(wnaVar)));
        }
        bundle.putCharSequence("android.verificationText", null);
        bundle.putParcelable("android.answerIntent", this.g);
        bundle.putParcelable("android.declineIntent", this.h);
        bundle.putParcelable("android.hangUpIntent", this.i);
    }

    @Override // defpackage.io9
    public final void b(b0d b0dVar) throws Resources.NotFoundException {
        Notification.CallStyle callStyleA;
        int i = Build.VERSION.SDK_INT;
        int i2 = this.e;
        wna wnaVar = this.f;
        Notification.Builder builder = (Notification.Builder) b0dVar.c;
        String string = null;
        if (i < 31) {
            builder.setContentTitle(wnaVar != null ? wnaVar.a : null);
            Bundle bundle = ((un9) this.b).w;
            CharSequence charSequence = (bundle == null || !bundle.containsKey("android.text")) ? null : ((un9) this.b).w.getCharSequence("android.text");
            if (charSequence == null) {
                if (i2 == 1) {
                    string = ((un9) this.b).a.getResources().getString(rtb.call_notification_incoming_text);
                } else if (i2 == 2) {
                    string = ((un9) this.b).a.getResources().getString(rtb.call_notification_ongoing_text);
                } else if (i2 == 3) {
                    string = ((un9) this.b).a.getResources().getString(rtb.call_notification_screening_text);
                }
                charSequence = string;
            }
            builder.setContentText(charSequence);
            if (wnaVar != null) {
                IconCompat iconCompat = wnaVar.b;
                if (iconCompat != null) {
                    wn9.c(builder, zn6.d(iconCompat, ((un9) this.b).a));
                }
                xn9.a(builder, vna.b(wnaVar));
            }
            vn9.b(builder, "call");
            return;
        }
        PendingIntent pendingIntent = this.g;
        if (i2 != 1) {
            PendingIntent pendingIntent2 = this.i;
            if (i2 == 2) {
                wnaVar.getClass();
                callStyleA = yn9.b(vna.b(wnaVar), pendingIntent2);
            } else if (i2 != 3) {
                if (Log.isLoggable("NotifCompat", 3)) {
                    String.valueOf(i2);
                }
                callStyleA = null;
            } else {
                wnaVar.getClass();
                callStyleA = yn9.c(vna.b(wnaVar), pendingIntent2, pendingIntent);
            }
        } else {
            wnaVar.getClass();
            callStyleA = yn9.a(vna.b(wnaVar), this.h, pendingIntent);
        }
        if (callStyleA != null) {
            callStyleA.setBuilder(builder);
            yn9.i(callStyleA, null);
            yn9.g(callStyleA, false);
        }
    }

    @Override // defpackage.io9
    public final String e() {
        return "androidx.core.app.NotificationCompat$CallStyle";
    }

    public final gn9 p(int i, int i2, int i3, PendingIntent pendingIntent) {
        Integer numValueOf = Integer.valueOf(hq3.a(((un9) this.b).a, i3));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) ((un9) this.b).a.getResources().getString(i2));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(numValueOf.intValue()), 0, spannableStringBuilder.length(), 18);
        gn9 gn9VarA = new fn9(IconCompat.c(((un9) this.b).a, i), spannableStringBuilder, pendingIntent, new Bundle()).a();
        gn9VarA.a.putBoolean("key_action_priority", true);
        return gn9VarA;
    }
}
