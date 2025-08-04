package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.g1f;
import defpackage.h1f;
import defpackage.i1f;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(g1f g1fVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        i1f i1fVarH = remoteActionCompat.a;
        if (g1fVar.e(1)) {
            i1fVarH = g1fVar.h();
        }
        remoteActionCompat.a = (IconCompat) i1fVarH;
        CharSequence charSequence = remoteActionCompat.b;
        if (g1fVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((h1f) g1fVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (g1fVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((h1f) g1fVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) g1fVar.g(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        if (g1fVar.e(5)) {
            z = ((h1f) g1fVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z;
        boolean z2 = remoteActionCompat.f;
        if (g1fVar.e(6)) {
            z2 = ((h1f) g1fVar).e.readInt() != 0;
        }
        remoteActionCompat.f = z2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, g1f g1fVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        g1fVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        g1fVar.i(1);
        g1fVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        g1fVar.i(2);
        Parcel parcel = ((h1f) g1fVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        g1fVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        g1fVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        g1fVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        g1fVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
