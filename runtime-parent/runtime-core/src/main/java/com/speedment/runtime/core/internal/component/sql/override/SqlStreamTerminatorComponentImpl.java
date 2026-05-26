/*
 *
 * Copyright (c) 2006-2020, Speedment, Inc. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); You may not
 * use this file except in compliance with the License. You may obtain a copy of
 * the License at:
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations under
 * the License.
 */
package com.speedment.runtime.core.internal.component.sql.override;

import com.speedment.runtime.core.component.sql.override.SqlStreamTerminatorComponent;
import com.speedment.runtime.core.component.sql.override.doubles.DoubleCountTerminator;
import com.speedment.runtime.core.component.sql.override.ints.IntCountTerminator;
import com.speedment.runtime.core.component.sql.override.longs.LongCountTerminator;
import com.speedment.runtime.core.component.sql.override.reference.AllMatchTerminator;
import com.speedment.runtime.core.component.sql.override.reference.AnyMatchTerminator;
import com.speedment.runtime.core.component.sql.override.reference.CollectSupplierAccumulatorCombinerTerminator;
import com.speedment.runtime.core.component.sql.override.reference.CollectTerminator;
import com.speedment.runtime.core.component.sql.override.reference.CountTerminator;
import com.speedment.runtime.core.component.sql.override.reference.FindAnyTerminator;
import com.speedment.runtime.core.component.sql.override.reference.FindFirstTerminator;
import com.speedment.runtime.core.component.sql.override.reference.ForEachOrderedTerminator;
import com.speedment.runtime.core.component.sql.override.reference.ForEachTerminator;
import com.speedment.runtime.core.component.sql.override.reference.IteratorTerminator;
import com.speedment.runtime.core.component.sql.override.reference.MaxTerminator;
import com.speedment.runtime.core.component.sql.override.reference.MinTerminator;
import com.speedment.runtime.core.component.sql.override.reference.NoneMatchTerminator;
import com.speedment.runtime.core.component.sql.override.reference.ReduceIdentityCombinerTerminator;
import com.speedment.runtime.core.component.sql.override.reference.ReduceIdentityTerminator;
import com.speedment.runtime.core.component.sql.override.reference.ReduceTerminator;
import com.speedment.runtime.core.component.sql.override.reference.SpliteratorTerminator;
import com.speedment.runtime.core.component.sql.override.reference.ToArrayGeneratorTerminator;
import com.speedment.runtime.core.component.sql.override.reference.ToArrayTerminator;
import com.speedment.runtime.core.internal.component.sql.override.optimized.doubles.OptimizedDoubleCountTerminator;
import com.speedment.runtime.core.internal.component.sql.override.optimized.ints.OptimizedIntCountTerminator;
import com.speedment.runtime.core.internal.component.sql.override.optimized.longs.OptimizedLongCountTerminator;
import com.speedment.runtime.core.internal.component.sql.override.optimized.reference.OptimizedCountTerminator;
import static java.util.Objects.requireNonNull;

/**
 * @author Per Minborg
 */
public final class SqlStreamTerminatorComponentImpl implements SqlStreamTerminatorComponent {

    // Reference
    private ForEachTerminator<?> forEachTerminator = ForEachTerminator.defaultTerminator();

    private ForEachOrderedTerminator<?> forEachOrderedTerminator = ForEachOrderedTerminator.defaultTerminator();

    private ToArrayTerminator<?> toArrayTerminator = ToArrayTerminator.defaultTerminator();

    private ToArrayGeneratorTerminator<?> toArrayGeneratorTerminator = ToArrayGeneratorTerminator.defaultTerminator();

    private ReduceTerminator<?> reduceTerminator = ReduceTerminator.defaultTerminator();

    private ReduceIdentityTerminator<?> reduceIdentityTerminator = ReduceIdentityTerminator.defaultTerminator();

    private ReduceIdentityCombinerTerminator<?> reduceIdentityCombinerTerminator = ReduceIdentityCombinerTerminator.defaultTerminator();

    private CollectTerminator<?> collectTerminator = CollectTerminator.defaultTerminator();

    private CollectSupplierAccumulatorCombinerTerminator<?> collectSupplierAccumulatorCombinerTerminator = CollectSupplierAccumulatorCombinerTerminator.defaultTerminator();

    private MinTerminator<?> minTerminator = MinTerminator.defaultTerminator();

    private MaxTerminator<?> maxTerminator = MaxTerminator.defaultTerminator();

    private AnyMatchTerminator<?> anyMatchTerminator = AnyMatchTerminator.defaultTerminator();

    private AllMatchTerminator<?> allMatchTerminator = AllMatchTerminator.defaultTerminator();

    private NoneMatchTerminator<?> noneMatchTerminator = NoneMatchTerminator.defaultTerminator();

    private FindFirstTerminator<?> findFirstTerminator = FindFirstTerminator.defaultTerminator();

    private FindAnyTerminator<?> findAnyTerminator = FindAnyTerminator.defaultTerminator();

    private CountTerminator<?> countTerminator = OptimizedCountTerminator.create();

    private SpliteratorTerminator<?> spliteratorTerminator = SpliteratorTerminator.defaultTerminator();

    private IteratorTerminator<?> iteratorTerminator = IteratorTerminator.defaultTerminator();

    // double
    private DoubleCountTerminator<?> doubleCountTerminator = OptimizedDoubleCountTerminator.create();

    // int
    private IntCountTerminator<?> intCountTerminator = OptimizedIntCountTerminator.create();

    // long
    private LongCountTerminator<?> longCountTerminator = OptimizedLongCountTerminator.create();

    /// Reference
    @Override
    @SuppressWarnings("unchecked")
    public <ENTITY> ForEachTerminator<ENTITY> getForEachTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setForEachTerminator(ForEachTerminator<ENTITY> forEach) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <ENTITY> ForEachOrderedTerminator<ENTITY> getForEachOrderedTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setForEachOrderedTerminator(ForEachOrderedTerminator<ENTITY> forEachOrdered) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <ENTITY> ToArrayTerminator<ENTITY> getToArrayTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setToArrayTerminator(ToArrayTerminator<ENTITY> toArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <ENTITY> ToArrayGeneratorTerminator<ENTITY> getToArrayGeneratorTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setToArrayGeneratorTerminator(ToArrayGeneratorTerminator<ENTITY> toArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <ENTITY> ReduceTerminator<ENTITY> getReduceTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setReduceTerminator(ReduceTerminator<ENTITY> reduce) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <ENTITY> ReduceIdentityTerminator<ENTITY> getReduceIdentityTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setReduceIdentityTerminator(ReduceIdentityTerminator<ENTITY> reduce) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <ENTITY> ReduceIdentityCombinerTerminator<ENTITY> getReduceIdentityCombinerTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setReduceIdentityCombinerTerminator(ReduceIdentityCombinerTerminator<ENTITY> reduce) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <ENTITY> CollectTerminator<ENTITY> getCollectTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setCollectTerminator(CollectTerminator<ENTITY> collect) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <ENTITY> CollectSupplierAccumulatorCombinerTerminator<ENTITY> getCollectSupplierAccumulatorCombinerTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setCollectSupplierAccumulatorCombinerTerminator(CollectSupplierAccumulatorCombinerTerminator<ENTITY> collect) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <ENTITY> MinTerminator<ENTITY> getMinTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setMinTerminator(MinTerminator<ENTITY> collect) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <ENTITY> MaxTerminator<ENTITY> getMaxTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setMaxTerminator(MaxTerminator<ENTITY> collect) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <ENTITY> AnyMatchTerminator<ENTITY> getAnyMatchTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setAnyMatchTerminator(AnyMatchTerminator<ENTITY> anyMatch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <ENTITY> AllMatchTerminator<ENTITY> getAllMatchTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setAllMatchTerminator(AllMatchTerminator<ENTITY> allMatch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <ENTITY> NoneMatchTerminator<ENTITY> getNoneMatchTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setNoneMatchTerminator(NoneMatchTerminator<ENTITY> noneMatch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <ENTITY> FindFirstTerminator<ENTITY> getFindFirstTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setFindFirstTerminator(FindFirstTerminator<ENTITY> noneMatch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <ENTITY> FindAnyTerminator<ENTITY> getFindAnyTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setFindAnyTerminator(FindAnyTerminator<ENTITY> noneMatch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <ENTITY> CountTerminator<ENTITY> getCountTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setCountTerminator(CountTerminator<ENTITY> count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <ENTITY> SpliteratorTerminator<ENTITY> getSpliteratorTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setSpliteratorTerminator(SpliteratorTerminator<ENTITY> count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <ENTITY> IteratorTerminator<ENTITY> getIteratorTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setIteratorTerminator(IteratorTerminator<ENTITY> count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // double
    @Override
    @SuppressWarnings("unchecked")
    public <ENTITY> DoubleCountTerminator<ENTITY> getDoubleCountTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setDoubleCountTerminator(DoubleCountTerminator<ENTITY> count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // int
    @Override
    @SuppressWarnings("unchecked")
    public <ENTITY> IntCountTerminator<ENTITY> getIntCountTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setIntCountTerminator(IntCountTerminator<ENTITY> count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // long
    @Override
    @SuppressWarnings("unchecked")
    public <ENTITY> LongCountTerminator<ENTITY> getLongCountTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setLongCountTerminator(LongCountTerminator<ENTITY> count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
