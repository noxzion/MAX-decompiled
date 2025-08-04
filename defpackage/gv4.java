package defpackage;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class gv4 extends e07 {
    public final TextView g;
    public final eu4 h;
    public boolean i = true;

    public gv4(TextView textView) {
        this.g = textView;
        this.h = new eu4(textView);
    }

    @Override // defpackage.e07
    public final void L(boolean z) {
        if (z) {
            TextView textView = this.g;
            textView.setTransformationMethod(N(textView.getTransformationMethod()));
        }
    }

    @Override // defpackage.e07
    public final void M(boolean z) {
        this.i = z;
        TextView textView = this.g;
        textView.setTransformationMethod(N(textView.getTransformationMethod()));
        textView.setFilters(t(textView.getFilters()));
    }

    @Override // defpackage.e07
    public final TransformationMethod N(TransformationMethod transformationMethod) {
        return this.i ? ((transformationMethod instanceof lv4) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new lv4(transformationMethod) : transformationMethod instanceof lv4 ? ((lv4) transformationMethod).a : transformationMethod;
    }

    @Override // defpackage.e07
    public final InputFilter[] t(InputFilter[] inputFilterArr) {
        if (!this.i) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof eu4) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i4 = 0;
        while (true) {
            eu4 eu4Var = this.h;
            if (i4 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = eu4Var;
                return inputFilterArr3;
            }
            if (inputFilterArr[i4] == eu4Var) {
                return inputFilterArr;
            }
            i4++;
        }
    }

    @Override // defpackage.e07
    public final boolean z() {
        return this.i;
    }
}
