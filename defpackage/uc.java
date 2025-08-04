package defpackage;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class uc extends fn implements DialogInterface {
    public final sc Y;

    public uc(Context context, int i) {
        super(context, g(context, i));
        this.Y = new sc(getContext(), this, getWindow());
    }

    public static int g(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(ylb.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // defpackage.fn, defpackage.g83, android.app.Dialog
    public void onCreate(Bundle bundle) {
        int i;
        ListAdapter listAdapter;
        View viewFindViewById;
        super.onCreate(bundle);
        sc scVar = this.Y;
        scVar.b.setContentView(scVar.F);
        int i2 = pob.parentPanel;
        Window window = scVar.c;
        View viewFindViewById2 = window.findViewById(i2);
        View viewFindViewById3 = viewFindViewById2.findViewById(pob.topPanel);
        View viewFindViewById4 = viewFindViewById2.findViewById(pob.contentPanel);
        View viewFindViewById5 = viewFindViewById2.findViewById(pob.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(pob.customPanel);
        View viewInflate = scVar.h;
        Context context = scVar.a;
        if (viewInflate == null) {
            viewInflate = scVar.i != 0 ? LayoutInflater.from(context).inflate(scVar.i, viewGroup, false) : null;
        }
        boolean z = viewInflate != null;
        if (!z || !sc.a(viewInflate)) {
            window.setFlags(131072, 131072);
        }
        if (z) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(pob.custom);
            frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
            if (scVar.j) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (scVar.g != null) {
                ((LinearLayout.LayoutParams) ((ad7) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View viewFindViewById6 = viewGroup.findViewById(pob.topPanel);
        View viewFindViewById7 = viewGroup.findViewById(pob.contentPanel);
        View viewFindViewById8 = viewGroup.findViewById(pob.buttonPanel);
        ViewGroup viewGroupB = sc.b(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupB2 = sc.b(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupB3 = sc.b(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(pob.scrollView);
        scVar.w = nestedScrollView;
        nestedScrollView.setFocusable(false);
        scVar.w.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupB2.findViewById(R.id.message);
        scVar.B = textView;
        if (textView != null) {
            CharSequence charSequence = scVar.f;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                scVar.w.removeView(scVar.B);
                if (scVar.g != null) {
                    ViewGroup viewGroup2 = (ViewGroup) scVar.w.getParent();
                    int iIndexOfChild = viewGroup2.indexOfChild(scVar.w);
                    viewGroup2.removeViewAt(iIndexOfChild);
                    viewGroup2.addView(scVar.g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroupB2.setVisibility(8);
                }
            }
        }
        Button button = (Button) viewGroupB3.findViewById(R.id.button1);
        scVar.k = button;
        jsc jscVar = scVar.L;
        button.setOnClickListener(jscVar);
        boolean zIsEmpty = TextUtils.isEmpty(scVar.l);
        int i3 = scVar.d;
        if (zIsEmpty && scVar.n == null) {
            scVar.k.setVisibility(8);
            i = 0;
        } else {
            scVar.k.setText(scVar.l);
            Drawable drawable = scVar.n;
            if (drawable != null) {
                drawable.setBounds(0, 0, i3, i3);
                scVar.k.setCompoundDrawables(scVar.n, null, null, null);
            }
            scVar.k.setVisibility(0);
            i = 1;
        }
        Button button2 = (Button) viewGroupB3.findViewById(R.id.button2);
        scVar.o = button2;
        button2.setOnClickListener(jscVar);
        if (TextUtils.isEmpty(scVar.p) && scVar.r == null) {
            scVar.o.setVisibility(8);
        } else {
            scVar.o.setText(scVar.p);
            Drawable drawable2 = scVar.r;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, i3, i3);
                scVar.o.setCompoundDrawables(scVar.r, null, null, null);
            }
            scVar.o.setVisibility(0);
            i |= 2;
        }
        Button button3 = (Button) viewGroupB3.findViewById(R.id.button3);
        scVar.s = button3;
        button3.setOnClickListener(jscVar);
        if (TextUtils.isEmpty(scVar.t) && scVar.v == null) {
            scVar.s.setVisibility(8);
        } else {
            scVar.s.setText(scVar.t);
            Drawable drawable3 = scVar.v;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, i3, i3);
                scVar.s.setCompoundDrawables(scVar.v, null, null, null);
            }
            scVar.s.setVisibility(0);
            i |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(ylb.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i == 1) {
                Button button4 = scVar.k;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button4.setLayoutParams(layoutParams);
            } else if (i == 2) {
                Button button5 = scVar.o;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button5.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button5.setLayoutParams(layoutParams2);
            } else if (i == 4) {
                Button button6 = scVar.s;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button6.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button6.setLayoutParams(layoutParams3);
            }
        }
        if (i == 0) {
            viewGroupB3.setVisibility(8);
        }
        if (scVar.C != null) {
            viewGroupB.addView(scVar.C, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(pob.title_template).setVisibility(8);
        } else {
            scVar.z = (ImageView) window.findViewById(R.id.icon);
            if ((!TextUtils.isEmpty(scVar.e)) && scVar.J) {
                TextView textView2 = (TextView) window.findViewById(pob.alertTitle);
                scVar.A = textView2;
                textView2.setText(scVar.e);
                int i4 = scVar.x;
                if (i4 != 0) {
                    scVar.z.setImageResource(i4);
                } else {
                    Drawable drawable4 = scVar.y;
                    if (drawable4 != null) {
                        scVar.z.setImageDrawable(drawable4);
                    } else {
                        scVar.A.setPadding(scVar.z.getPaddingLeft(), scVar.z.getPaddingTop(), scVar.z.getPaddingRight(), scVar.z.getPaddingBottom());
                        scVar.z.setVisibility(8);
                    }
                }
            } else {
                window.findViewById(pob.title_template).setVisibility(8);
                scVar.z.setVisibility(8);
                viewGroupB.setVisibility(8);
            }
        }
        boolean z2 = viewGroup.getVisibility() != 8;
        int i5 = (viewGroupB == null || viewGroupB.getVisibility() == 8) ? 0 : 1;
        boolean z3 = viewGroupB3.getVisibility() != 8;
        if (!z3 && (viewFindViewById = viewGroupB2.findViewById(pob.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i5 != 0) {
            NestedScrollView nestedScrollView2 = scVar.w;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = (scVar.f == null && scVar.g == null) ? null : viewGroupB.findViewById(pob.titleDividerNoCustom);
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroupB2.findViewById(pob.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = scVar.g;
        if (alertController$RecycleListView instanceof AlertController$RecycleListView) {
            alertController$RecycleListView.getClass();
            if (!z3 || i5 == 0) {
                alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i5 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.a, alertController$RecycleListView.getPaddingRight(), z3 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.b);
            }
        }
        if (!z2) {
            View view = scVar.g;
            if (view == null) {
                view = scVar.w;
            }
            if (view != null) {
                int i6 = i5 | (z3 ? 2 : 0);
                View viewFindViewById11 = window.findViewById(pob.scrollIndicatorUp);
                View viewFindViewById12 = window.findViewById(pob.scrollIndicatorDown);
                WeakHashMap weakHashMap = eaf.a;
                u9f.d(view, i6, 3);
                if (viewFindViewById11 != null) {
                    viewGroupB2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupB2.removeView(viewFindViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = scVar.g;
        if (alertController$RecycleListView2 == null || (listAdapter = scVar.D) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i7 = scVar.E;
        if (i7 > -1) {
            alertController$RecycleListView2.setItemChecked(i7, true);
            alertController$RecycleListView2.setSelection(i7);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.Y.w;
        if (nestedScrollView == null || !nestedScrollView.d(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.Y.w;
        if (nestedScrollView == null || !nestedScrollView.d(keyEvent)) {
            return super.onKeyUp(i, keyEvent);
        }
        return true;
    }

    @Override // defpackage.fn, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        sc scVar = this.Y;
        scVar.e = charSequence;
        TextView textView = scVar.A;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
