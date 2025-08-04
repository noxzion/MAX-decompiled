package defpackage;

import android.app.Notification;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class ho9 extends io9 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final wna g;
    public CharSequence h;
    public Boolean i;

    public ho9(wna wnaVar) {
        if (TextUtils.isEmpty(wnaVar.a)) {
            throw new IllegalArgumentException("User's name must not be empty.");
        }
        this.g = wnaVar;
    }

    @Override // defpackage.io9
    public final void a(Bundle bundle) {
        Bundle bundle2;
        super.a(bundle);
        wna wnaVar = this.g;
        bundle.putCharSequence("android.selfDisplayName", wnaVar.a);
        Bundle bundle3 = new Bundle();
        bundle3.putCharSequence("name", wnaVar.a);
        IconCompat iconCompat = wnaVar.b;
        if (iconCompat != null) {
            bundle2 = new Bundle();
            switch (iconCompat.a) {
                case -1:
                    bundle2.putParcelable("obj", (Parcelable) iconCompat.b);
                    break;
                case 0:
                default:
                    throw new IllegalArgumentException("Invalid icon");
                case 1:
                case 5:
                    bundle2.putParcelable("obj", (Bitmap) iconCompat.b);
                    break;
                case 2:
                case 4:
                case 6:
                    bundle2.putString("obj", (String) iconCompat.b);
                    break;
                case 3:
                    bundle2.putByteArray("obj", (byte[]) iconCompat.b);
                    break;
            }
            bundle2.putInt("type", iconCompat.a);
            bundle2.putInt("int1", iconCompat.e);
            bundle2.putInt("int2", iconCompat.f);
            bundle2.putString("string1", iconCompat.j);
            ColorStateList colorStateList = iconCompat.g;
            if (colorStateList != null) {
                bundle2.putParcelable("tint_list", colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.h;
            if (mode != IconCompat.k) {
                bundle2.putString("tint_mode", mode.name());
            }
        } else {
            bundle2 = null;
        }
        bundle3.putBundle("icon", bundle2);
        bundle3.putString("uri", wnaVar.c);
        bundle3.putString("key", wnaVar.d);
        bundle3.putBoolean("isBot", wnaVar.e);
        bundle3.putBoolean("isImportant", wnaVar.f);
        bundle.putBundle("android.messagingStyleUser", bundle3);
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", go9.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", go9.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    @Override // defpackage.io9
    public final void b(b0d b0dVar) {
        un9 un9Var = (un9) this.b;
        boolean zBooleanValue = false;
        if (un9Var == null || un9Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.i != null) {
            Boolean bool = this.i;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
        } else if (this.h != null) {
            zBooleanValue = true;
        }
        this.i = Boolean.valueOf(zBooleanValue);
        wna wnaVar = this.g;
        wnaVar.getClass();
        Notification.MessagingStyle messagingStyleA = do9.a(vna.b(wnaVar));
        Iterator it = this.e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            go9 go9Var = (go9) it.next();
            wna wnaVar2 = go9Var.c;
            Notification.MessagingStyle.Message messageB = fo9.b(go9Var.a, go9Var.b, wnaVar2 != null ? vna.b(wnaVar2) : null);
            String str = go9Var.e;
            if (str != null) {
                eo9.b(messageB, str, go9Var.f);
            }
            bo9.a(messagingStyleA, messageB);
        }
        Iterator it2 = this.f.iterator();
        while (it2.hasNext()) {
            go9 go9Var2 = (go9) it2.next();
            wna wnaVar3 = go9Var2.c;
            Notification.MessagingStyle.Message messageB2 = fo9.b(go9Var2.a, go9Var2.b, wnaVar3 == null ? null : vna.b(wnaVar3));
            String str2 = go9Var2.e;
            if (str2 != null) {
                eo9.b(messageB2, str2, go9Var2.f);
            }
            co9.a(messagingStyleA, messageB2);
        }
        this.i.getClass();
        bo9.c(messagingStyleA, this.h);
        do9.b(messagingStyleA, this.i.booleanValue());
        messagingStyleA.setBuilder((Notification.Builder) b0dVar.c);
    }

    @Override // defpackage.io9
    public final String e() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }
}
