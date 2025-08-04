package defpackage;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.Spannable;
import android.text.Spanned;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class bv4 implements fu4 {
    public final jj7 a;
    public final Context b;
    public final String c = bv4.class.getName();
    public final hcd d;
    public final pj5 e;
    public final r7e f;
    public final ConcurrentHashMap g;

    public bv4(jj7 jj7Var, Context context, t97 t97Var) {
        this.a = jj7Var;
        this.b = context;
        hcd hcdVarB = icd.b(0, 1, 2, 1);
        this.d = hcdVarB;
        this.e = ez3.x(new s0c(hcdVarB), 100L);
        this.f = new r7e(new zu4(t97Var, 0, this));
        this.g = new ConcurrentHashMap(25);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void c(View view) {
        if (view == 0 || view.getVisibility() != 0) {
            return;
        }
        if (view instanceof bu4) {
            ((bu4) view).b();
            return;
        }
        yld[] yldVarArr = null;
        spans = null;
        Object[] spans = null;
        int i = 0;
        if (view instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) view;
            int childCount = recyclerView.getChildCount();
            while (i < childCount) {
                View childAt = recyclerView.getChildAt(i);
                if (childAt != null) {
                    b7c b7cVarT = recyclerView.T(childAt);
                    bu4 bu4Var = b7cVarT instanceof bu4 ? (bu4) b7cVarT : null;
                    if (bu4Var == null) {
                        c(childAt);
                    } else {
                        bu4Var.b();
                    }
                }
                i++;
            }
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount2 = viewGroup.getChildCount();
            while (i < childCount2) {
                c(viewGroup.getChildAt(i));
                i++;
            }
            return;
        }
        if (view instanceof EditText) {
            ((EditText) view).requestLayout();
            return;
        }
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            CharSequence text = textView.getText();
            if (text instanceof Spannable) {
                int length = text.length();
                try {
                    Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
                    if (spanned != null) {
                        spans = spanned.getSpans(0, length, yld.class);
                    }
                } catch (Throwable unused) {
                }
                yldVarArr = (yld[]) spans;
            }
            if (yldVarArr == null) {
                return;
            }
            int length2 = yldVarArr.length;
            while (i < length2) {
                if (yldVarArr[i].b() instanceof hnd) {
                    textView.invalidate();
                }
                i++;
            }
        }
    }

    @Override // defpackage.fu4
    public final pj5 a() {
        return this.e;
    }

    @Override // defpackage.fu4
    public final void b(Activity activity) {
        View viewFindViewById = activity.findViewById(R.id.content);
        if (viewFindViewById == null) {
            return;
        }
        c(viewFindViewById);
    }
}
