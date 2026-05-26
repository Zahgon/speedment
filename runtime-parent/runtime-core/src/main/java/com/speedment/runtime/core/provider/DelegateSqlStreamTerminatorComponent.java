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
package com.speedment.runtime.core.provider;

import com.speedment.runtime.core.component.sql.override.SqlStreamTerminatorComponent;
import com.speedment.runtime.core.component.sql.override.doubles.DoubleCountTerminator;
import com.speedment.runtime.core.component.sql.override.ints.IntCountTerminator;
import com.speedment.runtime.core.component.sql.override.longs.LongCountTerminator;
import com.speedment.runtime.core.component.sql.override.reference.*;
import com.speedment.runtime.core.internal.component.sql.override.SqlStreamTerminatorComponentImpl;

/**
 * @author Per Minborg
 */
public final class DelegateSqlStreamTerminatorComponent implements SqlStreamTerminatorComponent {

    private final SqlStreamTerminatorComponent inner;

    public DelegateSqlStreamTerminatorComponent() {
        this.inner = new SqlStreamTerminatorComponentImpl();
    }

    @Override
    public <ENTITY> DoubleCountTerminator<ENTITY> getDoubleCountTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setDoubleCountTerminator(DoubleCountTerminator<ENTITY> count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> IntCountTerminator<ENTITY> getIntCountTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setIntCountTerminator(IntCountTerminator<ENTITY> count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> LongCountTerminator<ENTITY> getLongCountTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setLongCountTerminator(LongCountTerminator<ENTITY> count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> ForEachTerminator<ENTITY> getForEachTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setForEachTerminator(ForEachTerminator<ENTITY> forEach) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> ForEachOrderedTerminator<ENTITY> getForEachOrderedTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setForEachOrderedTerminator(ForEachOrderedTerminator<ENTITY> forEachOrdered) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> ToArrayTerminator<ENTITY> getToArrayTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setToArrayTerminator(ToArrayTerminator<ENTITY> toArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> ToArrayGeneratorTerminator<ENTITY> getToArrayGeneratorTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setToArrayGeneratorTerminator(ToArrayGeneratorTerminator<ENTITY> toArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> ReduceTerminator<ENTITY> getReduceTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setReduceTerminator(ReduceTerminator<ENTITY> reduce) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> ReduceIdentityTerminator<ENTITY> getReduceIdentityTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setReduceIdentityTerminator(ReduceIdentityTerminator<ENTITY> reduce) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> ReduceIdentityCombinerTerminator<ENTITY> getReduceIdentityCombinerTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setReduceIdentityCombinerTerminator(ReduceIdentityCombinerTerminator<ENTITY> reduce) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> CollectTerminator<ENTITY> getCollectTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setCollectTerminator(CollectTerminator<ENTITY> collect) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> CollectSupplierAccumulatorCombinerTerminator<ENTITY> getCollectSupplierAccumulatorCombinerTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setCollectSupplierAccumulatorCombinerTerminator(CollectSupplierAccumulatorCombinerTerminator<ENTITY> collect) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> MinTerminator<ENTITY> getMinTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setMinTerminator(MinTerminator<ENTITY> min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> MaxTerminator<ENTITY> getMaxTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setMaxTerminator(MaxTerminator<ENTITY> max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> AnyMatchTerminator<ENTITY> getAnyMatchTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setAnyMatchTerminator(AnyMatchTerminator<ENTITY> anyMatch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> AllMatchTerminator<ENTITY> getAllMatchTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setAllMatchTerminator(AllMatchTerminator<ENTITY> allMatch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> NoneMatchTerminator<ENTITY> getNoneMatchTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setNoneMatchTerminator(NoneMatchTerminator<ENTITY> allMatch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> FindFirstTerminator<ENTITY> getFindFirstTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setFindFirstTerminator(FindFirstTerminator<ENTITY> findFirst) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> FindAnyTerminator<ENTITY> getFindAnyTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setFindAnyTerminator(FindAnyTerminator<ENTITY> findAny) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> CountTerminator<ENTITY> getCountTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setCountTerminator(CountTerminator<ENTITY> count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> SpliteratorTerminator<ENTITY> getSpliteratorTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setSpliteratorTerminator(SpliteratorTerminator<ENTITY> spliterator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> IteratorTerminator<ENTITY> getIteratorTerminator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <ENTITY> void setIteratorTerminator(IteratorTerminator<ENTITY> iterator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
