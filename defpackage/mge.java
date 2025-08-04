package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.View;
import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public abstract class mge implements Parcelable {
    public static final lge a = new lge("");

    public final CharSequence a(Context context) {
        return b(context.getResources());
    }

    public final CharSequence b(Resources resources) {
        if (this instanceof hge) {
            return resources.getString(((hge) this).b);
        }
        if (this instanceof jge) {
            jge jgeVar = (jge) this;
            Object[] array = jgeVar.c.toArray(new Object[0]);
            return resources.getString(jgeVar.b, Arrays.copyOf(array, array.length));
        }
        if (this instanceof dge) {
            dge dgeVar = (dge) this;
            int i = dgeVar.c;
            return resources.getQuantityString(dgeVar.b, i, Integer.valueOf(i));
        }
        if (this instanceof lge) {
            return ((lge) this).b;
        }
        if (!(this instanceof fge)) {
            throw new NoWhenBranchMatchedException();
        }
        fge fgeVar = (fge) this;
        Object[] array2 = fgeVar.o.toArray(new Object[0]);
        return resources.getQuantityString(fgeVar.b, fgeVar.c, Arrays.copyOf(array2, array2.length));
    }

    public final CharSequence c(View view) {
        return b(view.getContext().getResources());
    }
}
