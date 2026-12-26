/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import net.minecraft.client.resources.data.IMetadataSection;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import today.flux.module.implement.World.scaffold.New;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class Class1501 {
    public final New new;
    public BlockPos blockPos;
    public EnumFacing enumFacing;

    /*
     * WARNING - void declaration
     */
    private Class1501(New new_, BlockPos blockPos, EnumFacing enumFacing) {
        void a;
        Class1501 a2;
        Class1501 class1501 = a2;
        a2.new = new_;
        class1501.blockPos = a;
        class1501.enumFacing = enumFacing;
    }

    public Class1501(New a, BlockPos a2, EnumFacing a3, IMetadataSection a4) {
        a5(a, a2, a3);
        Class1501 a5;
    }
}

