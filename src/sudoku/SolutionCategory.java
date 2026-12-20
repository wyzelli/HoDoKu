/*
 * Copyright (C) 2008-12  Bernhard Hobiger
 *
 * This file is part of HoDoKu.
 *
 * HoDoKu is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * HoDoKu is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with HoDoKu. If not, see <http://www.gnu.org/licenses/>.
 */

package sudoku;

/**
 *
 * @author hobiwan
 */
public enum SolutionCategory {
	SINGLES(java.util.ResourceBundle.getBundle("intl/SolutionCategory").getString("SINGLES")),
	INTERSECTIONS(java.util.ResourceBundle.getBundle("intl/SolutionCategory").getString("INTERSECTIONS")),
	SUBSETS(java.util.ResourceBundle.getBundle("intl/SolutionCategory").getString("SUBSETS")),
	BASIC_FISH(java.util.ResourceBundle.getBundle("intl/SolutionCategory").getString("BASIC_FISH")),
	FINNED_BASIC_FISH(java.util.ResourceBundle.getBundle("intl/SolutionCategory").getString("FINNED_BASIC_FISH")),
	FRANKEN_FISH(java.util.ResourceBundle.getBundle("intl/SolutionCategory").getString("FRANKEN_FISH")),
	FINNED_FRANKEN_FISH(java.util.ResourceBundle.getBundle("intl/SolutionCategory").getString("FINNED_FRANKEN_FISH")),
	MUTANT_FISH(java.util.ResourceBundle.getBundle("intl/SolutionCategory").getString("MUTANT_FISH")),
	FINNED_MUTANT_FISH(java.util.ResourceBundle.getBundle("intl/SolutionCategory").getString("FINNED_MUTANT_FISH")),
	SINGLE_DIGIT_PATTERNS(java.util.ResourceBundle.getBundle("intl/SolutionCategory").getString("SINGLE_DIGIT_PATTERNS")),
	COLORING(java.util.ResourceBundle.getBundle("intl/SolutionCategory").getString("COLORING")),
	UNIQUENESS(java.util.ResourceBundle.getBundle("intl/SolutionCategory").getString("UNIQUENESS")),
	CHAINS_AND_LOOPS(java.util.ResourceBundle.getBundle("intl/SolutionCategory").getString("CHAINS_AND_LOOPS")),
	WINGS(java.util.ResourceBundle.getBundle("intl/SolutionCategory").getString("WINGS")),
	ALMOST_LOCKED_SETS(java.util.ResourceBundle.getBundle("intl/SolutionCategory").getString("ALMOST_LOCKED_SETS")),
	ENUMERATIONS(java.util.ResourceBundle.getBundle("intl/SolutionCategory").getString("ENUMERATIONS")),
	MISCELLANEOUS(java.util.ResourceBundle.getBundle("intl/SolutionCategory").getString("MISCELLANEOUS")),
	LAST_RESORT(java.util.ResourceBundle.getBundle("intl/SolutionCategory").getString("LAST_RESORT"));

	private String categoryName;

	SolutionCategory() {
		// für XMLEncoder
	}

	SolutionCategory(String catName) {
		categoryName = catName;
	}

	@Override
	public String toString() {
		return "enum SolutionCategory: " + categoryName;
	}

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String name) {
		categoryName = name;
	}

	public boolean isFish() {
		if (this == BASIC_FISH || this == FINNED_BASIC_FISH || this == FRANKEN_FISH || this == FINNED_FRANKEN_FISH
				|| this == MUTANT_FISH || this == FINNED_MUTANT_FISH) {
			return true;
		}
		return false;
	}
}
